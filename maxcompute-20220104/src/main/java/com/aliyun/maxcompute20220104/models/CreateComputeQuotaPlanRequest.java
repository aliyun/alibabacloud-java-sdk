// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateComputeQuotaPlanRequest extends TeaModel {
    /**
     * <p>The name of the new plan. The name must be unique among all plans under the same level-1 quota.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>planA</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The level-1 quota configuration corresponding to the plan. The parameter field is used to specify the elastic reserved CUs for the level-1 quota.</p>
     */
    @NameInMap("quota")
    public CreateComputeQuotaPlanRequestQuota quota;

    public static CreateComputeQuotaPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateComputeQuotaPlanRequest self = new CreateComputeQuotaPlanRequest();
        return TeaModel.build(map, self);
    }

    public CreateComputeQuotaPlanRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateComputeQuotaPlanRequest setQuota(CreateComputeQuotaPlanRequestQuota quota) {
        this.quota = quota;
        return this;
    }
    public CreateComputeQuotaPlanRequestQuota getQuota() {
        return this.quota;
    }

    public static class CreateComputeQuotaPlanRequestQuotaParameter extends TeaModel {
        /**
         * <p>The elastic reserved CU value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("elasticReservedCU")
        public Long elasticReservedCU;

        public static CreateComputeQuotaPlanRequestQuotaParameter build(java.util.Map<String, ?> map) throws Exception {
            CreateComputeQuotaPlanRequestQuotaParameter self = new CreateComputeQuotaPlanRequestQuotaParameter();
            return TeaModel.build(map, self);
        }

        public CreateComputeQuotaPlanRequestQuotaParameter setElasticReservedCU(Long elasticReservedCU) {
            this.elasticReservedCU = elasticReservedCU;
            return this;
        }
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

    }

    public static class CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter extends TeaModel {
        /**
         * <p>The elastic reserved CU value.</p>
         * <blockquote>
         * <ul>
         * <li>The sum of elasticReservedCU for all level-2 quotas cannot exceed the elasticReservedCU of the level-1 quota.</li>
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
         * <li>The maxCU of a level-2 quota cannot exceed the maxCU of the level-1 quota.</li>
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
         * <p>The guaranteed reserved CUs.</p>
         * <blockquote>
         * <ul>
         * <li>The minCU of a level-2 quota cannot exceed its own maxCU.</li>
         * <li>The sum of minCU for all level-2 quotas cannot exceed the minCU of the level-1 quota.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("minCU")
        public Long minCU;

        public static CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter build(java.util.Map<String, ?> map) throws Exception {
            CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter self = new CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter();
            return TeaModel.build(map, self);
        }

        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setElasticReservedCU(Long elasticReservedCU) {
            this.elasticReservedCU = elasticReservedCU;
            return this;
        }
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setMaxCU(Long maxCU) {
            this.maxCU = maxCU;
            return this;
        }
        public Long getMaxCU() {
            return this.maxCU;
        }

        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter setMinCU(Long minCU) {
            this.minCU = minCU;
            return this;
        }
        public Long getMinCU() {
            return this.minCU;
        }

    }

    public static class CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList extends TeaModel {
        /**
         * <p>The nickname of the existing level-2 quota. This nickname is used to match the configuration. No new level-2 quotas are created when the plan is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>os_ComputeQuota</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The CU configuration for the level-2 quota.</p>
         */
        @NameInMap("parameter")
        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter parameter;

        public static CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList build(java.util.Map<String, ?> map) throws Exception {
            CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList self = new CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList();
            return TeaModel.build(map, self);
        }

        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList setParameter(CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public CreateComputeQuotaPlanRequestQuotaSubQuotaInfoListParameter getParameter() {
            return this.parameter;
        }

    }

    public static class CreateComputeQuotaPlanRequestQuota extends TeaModel {
        /**
         * <p>The elastic reserved CU value for the level-1 quota.</p>
         */
        @NameInMap("parameter")
        public CreateComputeQuotaPlanRequestQuotaParameter parameter;

        /**
         * <p>The complete list of CU configurations for existing level-2 quotas in this plan. The nicknames and the number of level-2 quotas must match the current list under the level-1 quota.</p>
         */
        @NameInMap("subQuotaInfoList")
        public java.util.List<CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList> subQuotaInfoList;

        public static CreateComputeQuotaPlanRequestQuota build(java.util.Map<String, ?> map) throws Exception {
            CreateComputeQuotaPlanRequestQuota self = new CreateComputeQuotaPlanRequestQuota();
            return TeaModel.build(map, self);
        }

        public CreateComputeQuotaPlanRequestQuota setParameter(CreateComputeQuotaPlanRequestQuotaParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public CreateComputeQuotaPlanRequestQuotaParameter getParameter() {
            return this.parameter;
        }

        public CreateComputeQuotaPlanRequestQuota setSubQuotaInfoList(java.util.List<CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList> subQuotaInfoList) {
            this.subQuotaInfoList = subQuotaInfoList;
            return this;
        }
        public java.util.List<CreateComputeQuotaPlanRequestQuotaSubQuotaInfoList> getSubQuotaInfoList() {
            return this.subQuotaInfoList;
        }

    }

}
