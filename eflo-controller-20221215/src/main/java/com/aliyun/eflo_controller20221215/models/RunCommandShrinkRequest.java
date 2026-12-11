// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class RunCommandShrinkRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must make sure that the value is unique among different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see How to ensure idempotence.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The content of the command. Take note of the following items:</p>
     * <ul>
     * <li>If you set <code>EnableParameter</code> to <code>true</code>, custom parameters are enabled in the command content.</li>
     * <li>Custom parameters are enclosed in <code>{{}}</code>. Spaces and line breaks before and after the parameter names in <code>{{}}</code> are ignored.</li>
     * <li>You can specify up to 20 custom parameters.</li>
     * <li>A custom parameter name can contain only letters, digits, hyphens (-), and underscores (_). The parameter name is not case-sensitive.</li>
     * <li>A custom parameter name cannot exceed 64 bytes in length.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ZWNobyAxMjM=</p>
     */
    @NameInMap("CommandContent")
    public String commandContent;

    /**
     * <p>The ID of the command.</p>
     * 
     * <strong>example:</strong>
     * <p>c-e996287206324975b5fbe1d***</p>
     */
    @NameInMap("CommandId")
    public String commandId;

    /**
     * <p>The encoding format of the script content. Valid values:</p>
     * <ul>
     * <li>PlainText: The content is not encoded and is transmitted in plaintext.</li>
     * <li>Base64: The content is Base64-encoded.</li>
     * </ul>
     * <p>Default value: PlainText. If you specify an invalid value, the value is processed as PlainText.</p>
     * 
     * <strong>example:</strong>
     * <p>Base64</p>
     */
    @NameInMap("ContentEncoding")
    public String contentEncoding;

    /**
     * <p>The description of the command.</p>
     * 
     * <strong>example:</strong>
     * <p>testDescription</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether the command contains custom parameters.</p>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableParameter")
    public Boolean enableParameter;

    /**
     * <p>The schedule for executing the command. Three scheduling methods are supported: execution at fixed intervals (based on Rate expressions), one-time execution at a specified time, and clock-based scheduled execution (based on Cron expressions).</p>
     * <ul>
     * <li><p>Execution at fixed intervals: Uses a Rate expression to execute the command at a specified interval. The interval can be specified in seconds (s), minutes (m), hours (h), or days (d). This method is suitable for scenarios where tasks are executed at fixed intervals. The format is <code>rate(&lt;interval value&gt;&lt;interval unit&gt;)</code>. For example, to execute the command every 5 minutes, use <code>rate(5m)</code>. Limits on fixed-interval execution: </p>
     * <ul>
     * <li>The interval cannot exceed 7 days or be less than 60 seconds, and must be greater than the timeout period of the scheduled task. </li>
     * <li>The execution interval is based only on the fixed frequency and is independent of the actual time required to execute the task. For example, if you set the interval to 5 minutes and the task takes 2 minutes to complete, the next execution starts 3 minutes after the task is completed. </li>
     * <li>The task is not executed immediately upon creation. For example, if you set the interval to 5 minutes, the command is not executed immediately when the task is created. Instead, the first execution starts 5 minutes after the task is created.</li>
     * </ul>
     * </li>
     * <li><p>One-time execution at a specified time: Executes the command once at the specified time zone and time. The format is <code>at(yyyy-MM-dd HH:mm:ss &lt;time zone&gt;)</code>. If you do not specify a time zone, the UTC time zone is used by default. The time zone supports the following three formats: Full name of the time zone, such as Asia/Shanghai and America/Los_Angeles. Offset of the time zone from Greenwich Mean Time (GMT), such as GMT+8:00 and GMT-7:00. When you use the GMT format, leading zeros are not supported for the hour. Time zone abbreviation: Only UTC is supported.
     * For example, to execute the command once at 13:15:30 on June 6, 2022 in the Asia/Shanghai time zone, use <code>at(2022-06-06 13:15:30 Asia/Shanghai)</code>. To execute the command once at 13:15:30 on June 6, 2022 in the GMT-7:00 time zone, use <code>at(2022-06-06 13:15:30 GMT-7:00)</code>.</p>
     * </li>
     * <li><p>Clock-based scheduled execution (based on Cron expressions): Uses a Cron expression to execute the command on a schedule. The format is <code>&lt;seconds&gt; &lt;minutes&gt; &lt;hours&gt; &lt;day of month&gt; &lt;month&gt; &lt;day of week&gt; &lt;year (optional)&gt; &lt;time zone&gt;</code>, which is <code>&lt;Cron expression&gt; &lt;time zone&gt;</code>. The execution time is calculated based on the Cron expression in the specified time zone. If you do not specify a time zone, the system time zone of the instance where the scheduled task runs is used by default. For more information about Cron expressions, see Cron expressions. The time zone supports the following three formats: </p>
     * <ul>
     * <li>Full name of the time zone, such as Asia/Shanghai and America/Los_Angeles. </li>
     * <li>Offset of the time zone from GMT, such as GMT+8:00 and GMT-7:00. When you use the GMT format, leading zeros are not supported for the hour. </li>
     * <li>Time zone abbreviation: Only UTC is supported.</li>
     * </ul>
     * <p>  For example, to execute the command once at 10:15 every day in 2022 in the Asia/Shanghai time zone, use <code>0 15 10 ? * * 2022 Asia/Shanghai</code>. To execute the command every 30 minutes from 10:00 to 11:30 every day in 2022 in the GMT+8:00 time zone, use <code>0 0/30 10-11 * * ? 2022 GMT+8:00</code>. To execute the command every 5 minutes from 14:00 to 14:55 every day in October every two years starting from 2022 in the UTC time zone, use <code>0 0/5 14 * 10 ? 2022/2 UTC</code>.</p>
     * </li>
     * </ul>
     */
    @NameInMap("Frequency")
    public String frequency;

    /**
     * <p>The launcher for script execution. The size cannot exceed 1 KB.</p>
     * 
     * <strong>example:</strong>
     * <p>python3 -u {{ACS::ScriptFileName|Ext(&quot;.py&quot;)}}</p>
     */
    @NameInMap("Launcher")
    public String launcher;

    /**
     * <p>The name of the command.</p>
     * 
     * <strong>example:</strong>
     * <p>testName</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The list of nodes. Array length: 1 to 100. The node IDs must belong to created Lingjun nodes. You can call the ListClusterNodes or ListFreeNodes operation to query the node IDs.</p>
     */
    @NameInMap("NodeIdList")
    public String nodeIdListShrink;

    /**
     * <p>The key-value pairs of custom parameters that are passed when the command is executed, if the command contains custom parameters. For example, if the command content is <code>echo {{name}}</code>, you can pass the key-value pair <code>{&quot;name&quot;:&quot;Jack&quot;}</code> by using the <code>Parameter</code> parameter. The custom parameter automatically replaces the variable <code>name</code>, generating a new command <code>echo Jack</code> to be executed.</p>
     * <p>You can specify 0 to 10 custom parameters. Take note of the following items:</p>
     * <ul>
     * <li>The key cannot be an empty string and can contain up to 64 characters.</li>
     * <li>The value can be an empty string.</li>
     * <li>After the custom parameters and the original command content are Base64-encoded, if you save the command, the size of the Base64-encoded command content cannot exceed 18 KB. If you do not save the command, the size cannot exceed 24 KB. You can use <code>KeepCommand</code> to specify whether to retain the command.</li>
     * <li>The set of custom parameter names must be a subset of the parameter set defined when the command is created. For parameters that are not passed, you can use empty strings.</li>
     * </ul>
     * <p>Default value: empty. An empty value indicates that this parameter is not specified and custom parameters are disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;Jack&quot;, &quot;accessKey&quot;:&quot;LTAI***********&quot;}</p>
     */
    @NameInMap("Parameters")
    public String parametersShrink;

    /**
     * <p>The execution mode of the command. Valid values:</p>
     * <ul>
     * <li>Once: Executes the command immediately.</li>
     * <li>Period: Executes the command on a schedule. If you set this parameter to <code>Period</code>, you must also specify the <code>Frequency</code> parameter.</li>
     * <li>NextRebootOnly: Automatically executes the command the next time the instance starts.</li>
     * <li>EveryReboot: Automatically executes the command every time the instance starts.</li>
     * </ul>
     * <p>Default value:</p>
     * <ul>
     * <li>If you do not specify the <code>Frequency</code> parameter, the default value is <code>Once</code>.</li>
     * <li>If you specify the <code>Frequency</code> parameter, the value is processed as <code>Period</code> regardless of whether this parameter is specified.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Once</p>
     */
    @NameInMap("RepeatMode")
    public String repeatMode;

    /**
     * <p>The mode used when the task is stopped manually or interrupted due to an execution timeout. Valid values:</p>
     * <p>Process: Stops the current script process.
     * ProcessTree: Stops the current process tree, which is the collection of the script process and all child processes created by it.</p>
     * 
     * <strong>example:</strong>
     * <p>ProcessTree</p>
     */
    @NameInMap("TerminationMode")
    public String terminationMode;

    /**
     * <p>The timeout period for executing the command, in seconds. A timeout occurs when the command cannot be executed due to process issues, missing modules, or missing Cloud Assistant Agent. After a timeout, the command process is forcibly terminated. Default value: 60.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("Timeout")
    public Integer timeout;

    /**
     * <p>The name of the user that executes the command on the instance. The name cannot exceed 255 characters in length.
     * For Linux instances, the default user is root.</p>
     * 
     * <strong>example:</strong>
     * <p>root</p>
     */
    @NameInMap("Username")
    public String username;

    /**
     * <p>You can customize the execution path of the command. Default paths:</p>
     * <p>Linux instances: The default execution path is the <code>/home</code> directory of the root user.</p>
     * 
     * <strong>example:</strong>
     * <p>/home/user</p>
     */
    @NameInMap("WorkingDir")
    public String workingDir;

    public static RunCommandShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RunCommandShrinkRequest self = new RunCommandShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RunCommandShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RunCommandShrinkRequest setCommandContent(String commandContent) {
        this.commandContent = commandContent;
        return this;
    }
    public String getCommandContent() {
        return this.commandContent;
    }

    public RunCommandShrinkRequest setCommandId(String commandId) {
        this.commandId = commandId;
        return this;
    }
    public String getCommandId() {
        return this.commandId;
    }

    public RunCommandShrinkRequest setContentEncoding(String contentEncoding) {
        this.contentEncoding = contentEncoding;
        return this;
    }
    public String getContentEncoding() {
        return this.contentEncoding;
    }

    public RunCommandShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public RunCommandShrinkRequest setEnableParameter(Boolean enableParameter) {
        this.enableParameter = enableParameter;
        return this;
    }
    public Boolean getEnableParameter() {
        return this.enableParameter;
    }

    public RunCommandShrinkRequest setFrequency(String frequency) {
        this.frequency = frequency;
        return this;
    }
    public String getFrequency() {
        return this.frequency;
    }

    public RunCommandShrinkRequest setLauncher(String launcher) {
        this.launcher = launcher;
        return this;
    }
    public String getLauncher() {
        return this.launcher;
    }

    public RunCommandShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public RunCommandShrinkRequest setNodeIdListShrink(String nodeIdListShrink) {
        this.nodeIdListShrink = nodeIdListShrink;
        return this;
    }
    public String getNodeIdListShrink() {
        return this.nodeIdListShrink;
    }

    public RunCommandShrinkRequest setParametersShrink(String parametersShrink) {
        this.parametersShrink = parametersShrink;
        return this;
    }
    public String getParametersShrink() {
        return this.parametersShrink;
    }

    public RunCommandShrinkRequest setRepeatMode(String repeatMode) {
        this.repeatMode = repeatMode;
        return this;
    }
    public String getRepeatMode() {
        return this.repeatMode;
    }

    public RunCommandShrinkRequest setTerminationMode(String terminationMode) {
        this.terminationMode = terminationMode;
        return this;
    }
    public String getTerminationMode() {
        return this.terminationMode;
    }

    public RunCommandShrinkRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }
    public Integer getTimeout() {
        return this.timeout;
    }

    public RunCommandShrinkRequest setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

    public RunCommandShrinkRequest setWorkingDir(String workingDir) {
        this.workingDir = workingDir;
        return this;
    }
    public String getWorkingDir() {
        return this.workingDir;
    }

}
