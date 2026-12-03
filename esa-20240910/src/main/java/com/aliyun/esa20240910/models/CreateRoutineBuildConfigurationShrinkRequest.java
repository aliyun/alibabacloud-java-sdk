// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateRoutineBuildConfigurationShrinkRequest extends TeaModel {
    /**
     * <p>The static asset directory.</p>
     * 
     * <strong>example:</strong>
     * <p>/root/user</p>
     */
    @NameInMap("AssetsDirectory")
    public String assetsDirectory;

    /**
     * <p>The branches that trigger a build. Specify an asterisk (*) to include all branches, or separate multiple specific branch names with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>feature/test,hotfix/test</p>
     */
    @NameInMap("BuildBranches")
    public String buildBranches;

    /**
     * <p>The build command.</p>
     * 
     * <strong>example:</strong>
     * <p>npm run build</p>
     */
    @NameInMap("BuildCommand")
    public String buildCommand;

    /**
     * <p>The environment variables.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;NODE_ENV&quot;:&quot;development&quot;}</p>
     */
    @NameInMap("EnvironmentVariables")
    public String environmentVariablesShrink;

    /**
     * <p>The ID of the Git account.</p>
     * 
     * <strong>example:</strong>
     * <p>3472021274759488</p>
     */
    @NameInMap("GitAccountId")
    public Long gitAccountId;

    /**
     * <p>The Git platform. Valid values: github, gitee, and upload.</p>
     * 
     * <strong>example:</strong>
     * <p>github</p>
     */
    @NameInMap("GitPlatform")
    public String gitPlatform;

    /**
     * <p>The installation command.</p>
     * 
     * <strong>example:</strong>
     * <p>npm install</p>
     */
    @NameInMap("InstallCommand")
    public String installCommand;

    /**
     * <p>Specifies whether the repository is private. Valid values:</p>
     * <ul>
     * <li>true: Yes.</li>
     * <li>false: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsPrivate")
    public Boolean isPrivate;

    /**
     * <p>The Node.js version. Valid values: <code>22.x</code>, <code>20.x</code>, <code>18.x</code>, <code>16.x</code>, <code>14.x</code>, and <code>12.x</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>22.x</p>
     */
    @NameInMap("NodeVersion")
    public String nodeVersion;

    /**
     * <p>The name of the production branch.</p>
     * 
     * <strong>example:</strong>
     * <p>main</p>
     */
    @NameInMap("ProductionBranch")
    public String productionBranch;

    /**
     * <p>The name of the repository.</p>
     * 
     * <strong>example:</strong>
     * <p>webdeck</p>
     */
    @NameInMap("Repository")
    public String repository;

    /**
     * <p>The root directory.</p>
     * 
     * <strong>example:</strong>
     * <p>/root/admin</p>
     */
    @NameInMap("RootDirectory")
    public String rootDirectory;

    /**
     * <p>The path to the Edge Routine entry file.</p>
     * 
     * <strong>example:</strong>
     * <p>/home</p>
     */
    @NameInMap("RoutineEntry")
    public String routineEntry;

    /**
     * <p>The name of the Edge Routine.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rwa-test</p>
     */
    @NameInMap("RoutineName")
    public String routineName;

    /**
     * <p>The name of the build template.</p>
     * 
     * <strong>example:</strong>
     * <p>react-router</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static CreateRoutineBuildConfigurationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRoutineBuildConfigurationShrinkRequest self = new CreateRoutineBuildConfigurationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateRoutineBuildConfigurationShrinkRequest setAssetsDirectory(String assetsDirectory) {
        this.assetsDirectory = assetsDirectory;
        return this;
    }
    public String getAssetsDirectory() {
        return this.assetsDirectory;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setBuildBranches(String buildBranches) {
        this.buildBranches = buildBranches;
        return this;
    }
    public String getBuildBranches() {
        return this.buildBranches;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setBuildCommand(String buildCommand) {
        this.buildCommand = buildCommand;
        return this;
    }
    public String getBuildCommand() {
        return this.buildCommand;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setEnvironmentVariablesShrink(String environmentVariablesShrink) {
        this.environmentVariablesShrink = environmentVariablesShrink;
        return this;
    }
    public String getEnvironmentVariablesShrink() {
        return this.environmentVariablesShrink;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setGitAccountId(Long gitAccountId) {
        this.gitAccountId = gitAccountId;
        return this;
    }
    public Long getGitAccountId() {
        return this.gitAccountId;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setGitPlatform(String gitPlatform) {
        this.gitPlatform = gitPlatform;
        return this;
    }
    public String getGitPlatform() {
        return this.gitPlatform;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setInstallCommand(String installCommand) {
        this.installCommand = installCommand;
        return this;
    }
    public String getInstallCommand() {
        return this.installCommand;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setIsPrivate(Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }
    public Boolean getIsPrivate() {
        return this.isPrivate;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setNodeVersion(String nodeVersion) {
        this.nodeVersion = nodeVersion;
        return this;
    }
    public String getNodeVersion() {
        return this.nodeVersion;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setProductionBranch(String productionBranch) {
        this.productionBranch = productionBranch;
        return this;
    }
    public String getProductionBranch() {
        return this.productionBranch;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setRepository(String repository) {
        this.repository = repository;
        return this;
    }
    public String getRepository() {
        return this.repository;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setRootDirectory(String rootDirectory) {
        this.rootDirectory = rootDirectory;
        return this;
    }
    public String getRootDirectory() {
        return this.rootDirectory;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setRoutineEntry(String routineEntry) {
        this.routineEntry = routineEntry;
        return this;
    }
    public String getRoutineEntry() {
        return this.routineEntry;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setRoutineName(String routineName) {
        this.routineName = routineName;
        return this;
    }
    public String getRoutineName() {
        return this.routineName;
    }

    public CreateRoutineBuildConfigurationShrinkRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
