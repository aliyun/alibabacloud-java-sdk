// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateComputeQuotaPlanRequest extends TeaModel {
    /**
     * <p>The name of the quota plan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>planA</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The quota properties.</p>
     */
    @NameInMap("quota")
    public UpdateComputeQuotaPlanRequestQuota quota;

    public static UpdateComputeQuotaPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateComputeQuotaPlanRequest self = new UpdateComputeQuotaPlanRequest();
        return TeaModel.build(map, self);
    }

    public UpdateComputeQuotaPlanRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateComputeQuotaPlanRequest setQuota(UpdateComputeQuotaPlanRequestQuota quota) {
        this.quota = quota;
        return this;
    }
    public UpdateComputeQuotaPlanRequestQuota getQuota() {
        return this.quota;
    }

    public static class UpdateComputeQuotaPlanRequestQuotaParameter extends TeaModel {
        /**
         * <p>The auto-scaling upper limit for general-purpose CPU computing of the level-1 quota, in CUs. The value must be a non-negative integer and cannot exceed the maxCU of the level-1 quota. A value of 0 indicates that auto-scaling is disabled. If you do not specify this parameter when you call the UpdateComputeQuotaPlan operation, the original value of the plan is retained. The auto-scaling upper limit of a level-2 quota for general-purpose CPU computing cannot exceed this value. If the upper limit is not configured, it is treated as 0 during validation. If you change the level-1 upper limit to 0, you must also explicitly set the upper limit to 0 in the same request for all level-2 quotas for general-purpose CPU computing that originally had a positive upper limit.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("autoScaleCPULimit")
        public Long autoScaleCPULimit;

        /**
         * <p>The number of elastic reserved CUs for the level-1 quota.</p>
         * <blockquote>
         * <ul>
         * <li>The ElasticReservedCU of the level-1 quota must be a multiple of 50.</li>
         * <li>The ElasticReservedCU of the level-1 quota must be greater than or equal to 0.</li>
         * <li>The ElasticReservedCU of the level-1 quota must be less than or equal to the MaxCU of the level-1 quota.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("elasticReservedCU")
        public Long elasticReservedCU;

        public static UpdateComputeQuotaPlanRequestQuotaParameter build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeQuotaPlanRequestQuotaParameter self = new UpdateComputeQuotaPlanRequestQuotaParameter();
            return TeaModel.build(map, self);
        }

        public UpdateComputeQuotaPlanRequestQuotaParameter setAutoScaleCPULimit(Long autoScaleCPULimit) {
            this.autoScaleCPULimit = autoScaleCPULimit;
            return this;
        }
        public Long getAutoScaleCPULimit() {
            return this.autoScaleCPULimit;
        }

        public UpdateComputeQuotaPlanRequestQuotaParameter setElasticReservedCU(Long elasticReservedCU) {
            this.elasticReservedCU = elasticReservedCU;
            return this;
        }
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

    }

    public static class UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter extends TeaModel {
        /**
         * <p>The auto-scaling upper limit for general-purpose CPU computing of the level-2 quota, in CUs. The value must be a non-negative integer and cannot exceed the auto-scaling upper limit of the level-1 quota. A value of 0 indicates that auto-scaling is disabled. If you do not specify this parameter when you call the UpdateComputeQuotaPlan operation, the original value of the plan is retained. If the upper limit is not configured, it is treated as 0 during validation. Therefore, if the level-1 upper limit is 0 or not configured, the upper limit of the level-2 quota for general-purpose CPU computing cannot be a positive number.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("autoScaleCPULimit")
        public Long autoScaleCPULimit;

        /**
         * <p>The number of elastic reserved CUs.</p>
         * <blockquote>
         * <ul>
         * <li>The ElasticReservedCU of the level-2 quota must be greater than or equal to 0. </li>
         * <li>The sum of the ElasticReservedCU of all level-2 quotas must be equal to the ElasticReservedCU of the level-1 quota.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("elasticReservedCU")
        public Long elasticReservedCU;

        /**
         * <p>The upper limit of reserved CUs.</p>
         * <blockquote>
         * <ul>
         * <li>The maxCU of the level-2 quota cannot exceed the maxCU of the level-1 quota.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("maxCU")
        public Long maxCU;

        /**
         * <p>The guaranteed number of reserved CUs.</p>
         * <blockquote>
         * <ul>
         * <li>The sum of the minCU of all level-2 quotas must be equal to the minCU of the level-1 quota.</li>
         * <li>The minCU of the level-2 quota cannot exceed its own maxCU.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("minCU")
        public Long minCU;

        public static UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter self = new UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter();
            return TeaModel.build(map, self);
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setAutoScaleCPULimit(Long autoScaleCPULimit) {
            this.autoScaleCPULimit = autoScaleCPULimit;
            return this;
        }
        public Long getAutoScaleCPULimit() {
            return this.autoScaleCPULimit;
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setElasticReservedCU(Long elasticReservedCU) {
            this.elasticReservedCU = elasticReservedCU;
            return this;
        }
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setMaxCU(Long maxCU) {
            this.maxCU = maxCU;
            return this;
        }
        public Long getMaxCU() {
            return this.maxCU;
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setMinCU(Long minCU) {
            this.minCU = minCU;
            return this;
        }
        public Long getMinCU() {
            return this.minCU;
        }

    }

    public static class UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList extends TeaModel {
        /**
         * <p>The nickname of the level-2 quota.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>os_ComputeQuota</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The properties of the level-2 quota.</p>
         */
        @NameInMap("parameter")
        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter parameter;

        public static UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList self = new UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList();
            return TeaModel.build(map, self);
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList setParameter(UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter getParameter() {
            return this.parameter;
        }

    }

    public static class UpdateComputeQuotaPlanRequestQuota extends TeaModel {
        /**
         * <p>The properties of the level-1 quota.</p>
         */
        @NameInMap("parameter")
        public UpdateComputeQuotaPlanRequestQuotaParameter parameter;

        /**
         * <p>The list of level-2 quotas.</p>
         */
        @NameInMap("subQuotaInfoList")
        public java.util.List<UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList> subQuotaInfoList;

        public static UpdateComputeQuotaPlanRequestQuota build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeQuotaPlanRequestQuota self = new UpdateComputeQuotaPlanRequestQuota();
            return TeaModel.build(map, self);
        }

        public UpdateComputeQuotaPlanRequestQuota setParameter(UpdateComputeQuotaPlanRequestQuotaParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public UpdateComputeQuotaPlanRequestQuotaParameter getParameter() {
            return this.parameter;
        }

        public UpdateComputeQuotaPlanRequestQuota setSubQuotaInfoList(java.util.List<UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList> subQuotaInfoList) {
            this.subQuotaInfoList = subQuotaInfoList;
            return this;
        }
        public java.util.List<UpdateComputeQuotaPlanRequestQuotaSubQuotaInfoList> getSubQuotaInfoList() {
            return this.subQuotaInfoList;
        }

    }

}
