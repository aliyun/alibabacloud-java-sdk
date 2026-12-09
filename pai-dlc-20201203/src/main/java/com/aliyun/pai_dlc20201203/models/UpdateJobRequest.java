// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class UpdateJobRequest extends TeaModel {
    /**
     * <p>The visibility of the job. You can only increase the visibility scope, but cannot decrease it. Valid values:</p>
     * <ul>
     * <li>PUBLIC: The job is visible to all users in the workspace.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("Accessibility")
    public String accessibility;

    /**
     * <p>The description of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a training job</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The hot replacement configuration.</p>
     */
    @NameInMap("HotReplaceSpec")
    public HotReplaceSpec hotReplaceSpec;

    /**
     * <p>The job specifications.</p>
     */
    @NameInMap("JobSpecs")
    public java.util.List<JobSpec> jobSpecs;

    /**
     * <p>The priority of the job. Valid values: 1 to 9.</p>
     * <ul>
     * <li>1: lowest priority.</li>
     * <li>9: highest priority.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Priority")
    public Integer priority;

    /**
     * <p>The user command.</p>
     * 
     * <strong>example:</strong>
     * <p>sleep 1d</p>
     */
    @NameInMap("UserCommand")
    public String userCommand;

    public static UpdateJobRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateJobRequest self = new UpdateJobRequest();
        return TeaModel.build(map, self);
    }

    public UpdateJobRequest setAccessibility(String accessibility) {
        this.accessibility = accessibility;
        return this;
    }
    public String getAccessibility() {
        return this.accessibility;
    }

    public UpdateJobRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateJobRequest setHotReplaceSpec(HotReplaceSpec hotReplaceSpec) {
        this.hotReplaceSpec = hotReplaceSpec;
        return this;
    }
    public HotReplaceSpec getHotReplaceSpec() {
        return this.hotReplaceSpec;
    }

    public UpdateJobRequest setJobSpecs(java.util.List<JobSpec> jobSpecs) {
        this.jobSpecs = jobSpecs;
        return this;
    }
    public java.util.List<JobSpec> getJobSpecs() {
        return this.jobSpecs;
    }

    public UpdateJobRequest setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public UpdateJobRequest setUserCommand(String userCommand) {
        this.userCommand = userCommand;
        return this;
    }
    public String getUserCommand() {
        return this.userCommand;
    }

}
