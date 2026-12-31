// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateGatewayElasticPolicyRequest extends TeaModel {
    /**
     * <p>The language of the response. A value of zh indicates Chinese, and a value of en indicates English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>Specifies whether to enable auto scaling. This parameter is required. A value of true indicates that auto scaling is enabled or the policy is updated. A value of false indicates shutdown. After auto scaling is disabled, no automatic release is performed on existing elastic nodes, and they continue to incur charges.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Elastic")
    public Boolean elastic;

    /**
     * <p>The scaling method. This parameter is required when auto scaling is enabled. CronHPA indicates time-based scaling, and AutoHPA indicates load-based scaling.</p>
     * 
     * <strong>example:</strong>
     * <p>CronHPA</p>
     */
    @NameInMap("ElasticType")
    public String elasticType;

    /**
     * <p>The time periods during which automatic scale-in is allowed daily. This parameter is required when you use AutoHPA. You can configure 1 to 3 non-overlapping time periods, which cannot cover the entire day. Automatic scale-out is still allowed outside these time periods.</p>
     */
    @NameInMap("EnableScaleTimePolicyList")
    public java.util.List<UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList> enableScaleTimePolicyList;

    /**
     * <p>The unique ID of the target gateway. This parameter is required. You can view the ID in the cloud-native gateway list in the MSE console.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-1a2b3c4d5e6f****</p>
     */
    @NameInMap("GatewayUniqueId")
    public String gatewayUniqueId;

    /**
     * <p>Specifies the load watermark for scaling when you use AutoHPA. A value of true indicates that the warning watermark is used. A value of false indicates that the safe watermark is used.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("LoadWarningThreshold")
    public Boolean loadWarningThreshold;

    /**
     * <p>The maximum total number of nodes for the gateway when scaling based on load watermarks, including fixed nodes. This parameter is required when you use AutoHPA. The value must be greater than the number of fixed nodes. The default upper limit is twice the number of fixed nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxReplica")
    public Integer maxReplica;

    /**
     * <p>The scheduled scaling policy executed daily based on UTC+8. This parameter is required when you use CronHPA. You can configure Settings for 1 to 3 time periods. Each period must be at least 2 hours long and can span across days. Time periods cannot overlap, and the start and end times cannot be duplicated. Commit the complete list of time periods when you update the policy.</p>
     */
    @NameInMap("TimePolicyList")
    public java.util.List<UpdateGatewayElasticPolicyRequestTimePolicyList> timePolicyList;

    public static UpdateGatewayElasticPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayElasticPolicyRequest self = new UpdateGatewayElasticPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayElasticPolicyRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateGatewayElasticPolicyRequest setElastic(Boolean elastic) {
        this.elastic = elastic;
        return this;
    }
    public Boolean getElastic() {
        return this.elastic;
    }

    public UpdateGatewayElasticPolicyRequest setElasticType(String elasticType) {
        this.elasticType = elasticType;
        return this;
    }
    public String getElasticType() {
        return this.elasticType;
    }

    public UpdateGatewayElasticPolicyRequest setEnableScaleTimePolicyList(java.util.List<UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList> enableScaleTimePolicyList) {
        this.enableScaleTimePolicyList = enableScaleTimePolicyList;
        return this;
    }
    public java.util.List<UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList> getEnableScaleTimePolicyList() {
        return this.enableScaleTimePolicyList;
    }

    public UpdateGatewayElasticPolicyRequest setGatewayUniqueId(String gatewayUniqueId) {
        this.gatewayUniqueId = gatewayUniqueId;
        return this;
    }
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

    public UpdateGatewayElasticPolicyRequest setLoadWarningThreshold(Boolean loadWarningThreshold) {
        this.loadWarningThreshold = loadWarningThreshold;
        return this;
    }
    public Boolean getLoadWarningThreshold() {
        return this.loadWarningThreshold;
    }

    public UpdateGatewayElasticPolicyRequest setMaxReplica(Integer maxReplica) {
        this.maxReplica = maxReplica;
        return this;
    }
    public Integer getMaxReplica() {
        return this.maxReplica;
    }

    public UpdateGatewayElasticPolicyRequest setTimePolicyList(java.util.List<UpdateGatewayElasticPolicyRequestTimePolicyList> timePolicyList) {
        this.timePolicyList = timePolicyList;
        return this;
    }
    public java.util.List<UpdateGatewayElasticPolicyRequestTimePolicyList> getTimePolicyList() {
        return this.timePolicyList;
    }

    public static class UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList extends TeaModel {
        /**
         * <p>The end time for allowed automatic scale-in, based on UTC+8. The format is HH:mm in the 24-hour clock system. If the end time is earlier than the start time, it indicates that the period ends on the next day.</p>
         * 
         * <strong>example:</strong>
         * <p>06:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The start time for allowed automatic scale-in, based on UTC+8. The format is HH:mm in the 24-hour clock system.</p>
         * 
         * <strong>example:</strong>
         * <p>01:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList build(java.util.Map<String, ?> map) throws Exception {
            UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList self = new UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList();
            return TeaModel.build(map, self);
        }

        public UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public UpdateGatewayElasticPolicyRequestEnableScaleTimePolicyList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class UpdateGatewayElasticPolicyRequestTimePolicyList extends TeaModel {
        /**
         * <p>The target total number of nodes for the gateway during the time period, including fixed nodes. The value must be greater than the number of fixed nodes. The default upper limit is twice the number of fixed nodes. For example, if the gateway has 10 fixed nodes, setting this parameter to 20 indicates that 10 elastic nodes are added.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("DesiredReplica")
        public Integer desiredReplica;

        /**
         * <p>The end time for scheduled scale-out, based on UTC+8. The format is HH:mm in the 24-hour clock system. If the end time is earlier than the start time, it indicates that the period ends on the next day. After the time period ends, the gateway is scaled in to the fixed number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>14:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The start time for scheduled scale-out, based on UTC+8. The format is HH:mm in the 24-hour clock system.</p>
         * 
         * <strong>example:</strong>
         * <p>11:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static UpdateGatewayElasticPolicyRequestTimePolicyList build(java.util.Map<String, ?> map) throws Exception {
            UpdateGatewayElasticPolicyRequestTimePolicyList self = new UpdateGatewayElasticPolicyRequestTimePolicyList();
            return TeaModel.build(map, self);
        }

        public UpdateGatewayElasticPolicyRequestTimePolicyList setDesiredReplica(Integer desiredReplica) {
            this.desiredReplica = desiredReplica;
            return this;
        }
        public Integer getDesiredReplica() {
            return this.desiredReplica;
        }

        public UpdateGatewayElasticPolicyRequestTimePolicyList setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public UpdateGatewayElasticPolicyRequestTimePolicyList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

}
