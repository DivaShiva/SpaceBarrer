package net.botwithus;

import net.botwithus.rs3.imgui.ImGui;
import net.botwithus.rs3.imgui.ImGuiWindowFlag;
import net.botwithus.rs3.script.ScriptConsole;
import net.botwithus.rs3.script.ScriptGraphicsContext;

public class SkeletonScriptGraphicsContext extends ScriptGraphicsContext {

    private SkeletonScript script;
    private String minDialogueWaitInput = "30";
    private String maxDialogueWaitInput = "60";

    public SkeletonScriptGraphicsContext(ScriptConsole scriptConsole, SkeletonScript script) {
        super(scriptConsole);
        this.script = script;
    }

    @Override
    public void drawSettings() {
        if (ImGui.Begin("My script", ImGuiWindowFlag.None.getValue())) {
            if (ImGui.BeginTabBar("My bar", ImGuiWindowFlag.None.getValue())) {
                if (ImGui.BeginTabItem("Settings", ImGuiWindowFlag.None.getValue())) {
                    ImGui.Text("Welcome to my script!");
                    ImGui.Text("My scripts state is: " + script.getBotState());
                    
                    ImGui.Separator();
                    ImGui.Text("Waiting Settings");
                    
                    if (ImGui.Button("Start")) {
                        script.setBotState(SkeletonScript.BotState.DIALOGUE_CLICKING);
                    }
                    ImGui.SameLine();
                    if (ImGui.Button("Stop")) {
                        script.setBotState(SkeletonScript.BotState.IDLE);
                    }
                    
                    ImGui.Separator();
                    ImGui.Text("Min wait time (seconds):");
                    minDialogueWaitInput = ImGui.InputText("##minDialogueWait", minDialogueWaitInput);
                    
                    ImGui.Text("Max wait time (seconds):");
                    maxDialogueWaitInput = ImGui.InputText("##maxDialogueWait", maxDialogueWaitInput);
                    
                    if (ImGui.Button("Apply Wait Times")) {
                        try {
                            int minSeconds = Integer.parseInt(minDialogueWaitInput);
                            int maxSeconds = Integer.parseInt(maxDialogueWaitInput);
                            if (minSeconds > 0 && maxSeconds >= minSeconds) {
                                script.setMinDialogueWaitTime(minSeconds * 1000);
                                script.setMaxDialogueWaitTime(maxSeconds * 1000);
                                script.println("Wait times updated: " + minSeconds + "s - " + maxSeconds + "s");
                            } else {
                                script.println("Invalid values: Min must be > 0 and Max must be >= Min");
                            }
                        } catch (NumberFormatException e) {
                            script.println("Please enter valid numbers");
                        }
                    }
                    
                    ImGui.EndTabItem();
                }
                if (ImGui.BeginTabItem("Other", ImGuiWindowFlag.None.getValue())) {
                    script.setSomeBool(ImGui.Checkbox("Are you cool?", script.isSomeBool()));
                    ImGui.EndTabItem();
                }
                ImGui.EndTabBar();
            }
            ImGui.End();
        }

    }

    @Override
    public void drawOverlay() {
        super.drawOverlay();
    }
}
