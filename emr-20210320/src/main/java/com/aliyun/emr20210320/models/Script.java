// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class Script extends TeaModel {
    /**
     * <p>The execution failure policy. Valid values:</p>
     * <ul>
     * <li>FAILED_CONTINUE: Does not block cluster creation or cluster scaling upon failure.</li>
     * <li>FAILED_BLOCK: Blocks cluster creation or cluster scaling upon failure.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FAILED_CONTINUE</p>
     */
    @NameInMap("ExecutionFailStrategy")
    public String executionFailStrategy;

    /**
     * <p>The execution timing of the script. Valid values:</p>
     * <ul>
     * <li>BEFORE_INSTALL: Before the application is installed.</li>
     * <li>BEFORE_START: Before the application is started.</li>
     * <li>AFTER_STARTED: After the application is started.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>BEFORE_INSTALL</p>
     */
    @NameInMap("ExecutionMoment")
    public String executionMoment;

    /**
     * <p>The node selector.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("NodeSelector")
    public NodeSelector nodeSelector;

    /**
     * <blockquote>
     * <p><strong>[Deprecated]</strong> Scripts are executed in the order in which they are defined.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Priority")
    @Deprecated
    public Integer priority;

    /**
     * <p>The execution parameters of the script. Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>-host 10.0.10.5 -m 30</p>
     */
    @NameInMap("ScriptArgs")
    public String scriptArgs;

    /**
     * <p>The name of the script. Required. The name must be 1 to 64 characters in length and must start with a letter or a Chinese character. It cannot start with http:// or https://. It can contain Chinese characters, English letters, digits, underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ScriptName-1</p>
     */
    @NameInMap("ScriptName")
    public String scriptName;

    /**
     * <p>The OSS path of the script. Required. Must start with oss://.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://bucket1/update_hosts.sh</p>
     */
    @NameInMap("ScriptPath")
    public String scriptPath;

    public static Script build(java.util.Map<String, ?> map) throws Exception {
        Script self = new Script();
        return TeaModel.build(map, self);
    }

    public Script setExecutionFailStrategy(String executionFailStrategy) {
        this.executionFailStrategy = executionFailStrategy;
        return this;
    }
    public String getExecutionFailStrategy() {
        return this.executionFailStrategy;
    }

    public Script setExecutionMoment(String executionMoment) {
        this.executionMoment = executionMoment;
        return this;
    }
    public String getExecutionMoment() {
        return this.executionMoment;
    }

    public Script setNodeSelector(NodeSelector nodeSelector) {
        this.nodeSelector = nodeSelector;
        return this;
    }
    public NodeSelector getNodeSelector() {
        return this.nodeSelector;
    }

    @Deprecated
    public Script setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public Script setScriptArgs(String scriptArgs) {
        this.scriptArgs = scriptArgs;
        return this;
    }
    public String getScriptArgs() {
        return this.scriptArgs;
    }

    public Script setScriptName(String scriptName) {
        this.scriptName = scriptName;
        return this;
    }
    public String getScriptName() {
        return this.scriptName;
    }

    public Script setScriptPath(String scriptPath) {
        this.scriptPath = scriptPath;
        return this;
    }
    public String getScriptPath() {
        return this.scriptPath;
    }

}
