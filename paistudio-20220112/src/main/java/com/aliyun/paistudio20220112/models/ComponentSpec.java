// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ComponentSpec extends TeaModel {
    /**
     * <p>The code directory configuration.</p>
     */
    @NameInMap("CodeDir")
    public Location codeDir;

    /**
     * <p>The command used to submit the job.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>python -m training_utils.launch</p>
     */
    @NameInMap("Command")
    public String command;

    /**
     * <p>The list of hyperparameter settings.</p>
     */
    @NameInMap("HyperParameters")
    public java.util.List<HyperParameterDefinition> hyperParameters;

    /**
     * <p>The Docker image used to run the algorithm job.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>registry.cn-shanghai.aliyuncs.com/pai-training/kmeans:v1.0.0</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>The list of input data channel configurations.</p>
     */
    @NameInMap("InputChannels")
    public java.util.List<Channel> inputChannels;

    /**
     * <p>The type of training job used when running the algorithm.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TFJob</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>The list of metric definitions.</p>
     */
    @NameInMap("MetricDefinitions")
    public java.util.List<MetricDefinition> metricDefinitions;

    /**
     * <p>The list of output data channel configurations.</p>
     */
    @NameInMap("OutputChannels")
    public java.util.List<Channel> outputChannels;

    /**
     * <p>The list of resource requirement configurations.</p>
     */
    @NameInMap("ResourceRequirements")
    public java.util.List<ConditionExpression> resourceRequirements;

    public static ComponentSpec build(java.util.Map<String, ?> map) throws Exception {
        ComponentSpec self = new ComponentSpec();
        return TeaModel.build(map, self);
    }

    public ComponentSpec setCodeDir(Location codeDir) {
        this.codeDir = codeDir;
        return this;
    }
    public Location getCodeDir() {
        return this.codeDir;
    }

    public ComponentSpec setCommand(String command) {
        this.command = command;
        return this;
    }
    public String getCommand() {
        return this.command;
    }

    public ComponentSpec setHyperParameters(java.util.List<HyperParameterDefinition> hyperParameters) {
        this.hyperParameters = hyperParameters;
        return this;
    }
    public java.util.List<HyperParameterDefinition> getHyperParameters() {
        return this.hyperParameters;
    }

    public ComponentSpec setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public ComponentSpec setInputChannels(java.util.List<Channel> inputChannels) {
        this.inputChannels = inputChannels;
        return this;
    }
    public java.util.List<Channel> getInputChannels() {
        return this.inputChannels;
    }

    public ComponentSpec setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public ComponentSpec setMetricDefinitions(java.util.List<MetricDefinition> metricDefinitions) {
        this.metricDefinitions = metricDefinitions;
        return this;
    }
    public java.util.List<MetricDefinition> getMetricDefinitions() {
        return this.metricDefinitions;
    }

    public ComponentSpec setOutputChannels(java.util.List<Channel> outputChannels) {
        this.outputChannels = outputChannels;
        return this;
    }
    public java.util.List<Channel> getOutputChannels() {
        return this.outputChannels;
    }

    public ComponentSpec setResourceRequirements(java.util.List<ConditionExpression> resourceRequirements) {
        this.resourceRequirements = resourceRequirements;
        return this;
    }
    public java.util.List<ConditionExpression> getResourceRequirements() {
        return this.resourceRequirements;
    }

}
