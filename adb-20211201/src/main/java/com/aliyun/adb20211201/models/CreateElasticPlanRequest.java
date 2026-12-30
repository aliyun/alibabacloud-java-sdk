// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CreateElasticPlanRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable <strong>proportional elastic scaling for Elastic IO Units (EIUs)</strong>.
     * Valid values:</p>
     * <ul>
     * <li>true: Enables the feature. After this feature is enabled, storage resources scale along with compute resources. You cannot specify the target specifications or cron expression.</li>
     * <li>false: Disables the feature.<blockquote>
     * <ul>
     * <li>This parameter is required when Type is set to WORKER. Do not specify this parameter when Type is set to EXECUTOR.</li>
     * <li>Each cluster supports only one storage elastic plan with proportional elastic scaling for EIUs enabled. After you enable this type of elastic plan, you cannot enable other storage elastic plans.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoScale")
    public Boolean autoScale;

    /**
     * <p>The cron expression that specifies the scaling cycle and scaling time of the elastic plan.</p>
     * <blockquote>
     * <p>This parameter is required when the Type parameter is set to EXECUTOR.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0 20 14 * * ?</p>
     */
    @NameInMap("CronExpression")
    public String cronExpression;

    /**
     * <p>The cluster ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/454250.html">DescribeDBClusters</a> operation to query the cluster ID.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-wz9509beptiz****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The name of the elastic plan.</p>
     * <blockquote>
     * <p>The name must be 2 to 30 characters in length. It must start with a letter and can contain only letters, digits, and underscores (_).</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ElasticPlanName")
    public String elasticPlanName;

    /**
     * <p>Specifies whether to enable the elastic plan immediately after it is created.
     * Valid values:</p>
     * <ul>
     * <li>true: Enables the elastic plan immediately.</li>
     * <li>false: Does not enable the elastic plan.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The end time.</p>
     * <blockquote>
     * <p>Specify the time in the yyyy-MM-ddTHH:mm:ssZ format.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2025-01-01T12:01:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The name of the resource group.</p>
     * <blockquote>
     * <ul>
     * <li>If you want to create an elastic plan for an Interactive resource group (that is, an elastic plan for compute resources), you must specify the resource group name. If you want to create an elastic plan for Elastic IO Units (EIUs), you do not need to specify the resource group name.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/459446.html">DescribeDBResourceGroup</a> operation to query the resource group name of a specified cluster.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ResourceGroupName")
    public String resourceGroupName;

    /**
     * <p>The start time.</p>
     * <blockquote>
     * <p>Specify the time in the yyyy-MM-ddTHH:mm:ssZ format.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2022-01-01T12:01:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The target specifications.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required unless the elastic resource type is <strong>Elastic IO Unit (EIU) elastic plan</strong> and <strong>proportional default scaling for EIUs</strong> is enabled.</li>
     * <li>You can call the <a href="https://help.aliyun.com/document_detail/601278.html">DescribeElasticPlanSpecifications</a> operation to query the supported scaling specifications for elastic plans.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>32ACU</p>
     */
    @NameInMap("TargetSize")
    public String targetSize;

    /**
     * <p>The type of the elastic plan.
     * Valid values:</p>
     * <ul>
     * <li>EXECUTOR: Interactive resource group, which indicates compute resources.</li>
     * <li>WORKER: Elastic IO Units (EIUs).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>EXECUTOR</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateElasticPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateElasticPlanRequest self = new CreateElasticPlanRequest();
        return TeaModel.build(map, self);
    }

    public CreateElasticPlanRequest setAutoScale(Boolean autoScale) {
        this.autoScale = autoScale;
        return this;
    }
    public Boolean getAutoScale() {
        return this.autoScale;
    }

    public CreateElasticPlanRequest setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
        return this;
    }
    public String getCronExpression() {
        return this.cronExpression;
    }

    public CreateElasticPlanRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateElasticPlanRequest setElasticPlanName(String elasticPlanName) {
        this.elasticPlanName = elasticPlanName;
        return this;
    }
    public String getElasticPlanName() {
        return this.elasticPlanName;
    }

    public CreateElasticPlanRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CreateElasticPlanRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public CreateElasticPlanRequest setResourceGroupName(String resourceGroupName) {
        this.resourceGroupName = resourceGroupName;
        return this;
    }
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public CreateElasticPlanRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public CreateElasticPlanRequest setTargetSize(String targetSize) {
        this.targetSize = targetSize;
        return this;
    }
    public String getTargetSize() {
        return this.targetSize;
    }

    public CreateElasticPlanRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
