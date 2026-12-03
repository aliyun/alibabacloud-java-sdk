// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateComputeSubQuotaRequest extends TeaModel {
    /**
     * <p>The complete list of target secondary quotas. Each item must contain a unique nickName and the compute resource parameter. If you submit an empty list or omit this list, the system processes it as an empty target list.</p>
     */
    @NameInMap("subQuotaInfoList")
    public java.util.List<UpdateComputeSubQuotaRequestSubQuotaInfoList> subQuotaInfoList;

    public static UpdateComputeSubQuotaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateComputeSubQuotaRequest self = new UpdateComputeSubQuotaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateComputeSubQuotaRequest setSubQuotaInfoList(java.util.List<UpdateComputeSubQuotaRequestSubQuotaInfoList> subQuotaInfoList) {
        this.subQuotaInfoList = subQuotaInfoList;
        return this;
    }
    public java.util.List<UpdateComputeSubQuotaRequestSubQuotaInfoList> getSubQuotaInfoList() {
        return this.subQuotaInfoList;
    }

    public static class UpdateComputeSubQuotaRequestSubQuotaInfoListParameter extends TeaModel {
        /**
         * <p>Specifies whether to enable priority.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enablePriority")
        public Boolean enablePriority;

        /**
         * <p>Specifies whether the resources are exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("forceReservedMin")
        public Boolean forceReservedMin;

        /**
         * <p>The upper limit of reserved CUs.</p>
         * <blockquote>
         * <ul>
         * <li>The maxCU value of a secondary quota cannot exceed the maxCU value of the primary quota.</li>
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
         * <li>The minCU value of a secondary quota cannot exceed its own maxCU value.</li>
         * <li>The sum of minCU values of all secondary quotas cannot exceed the minCU value of the primary quota.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("minCU")
        public Long minCU;

        /**
         * <p>The scheduling policy.</p>
         * 
         * <strong>example:</strong>
         * <p>Fifo</p>
         */
        @NameInMap("schedulerType")
        public String schedulerType;

        /**
         * <p>The CU limit for a single job.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("singleJobCULimit")
        public Long singleJobCULimit;

        public static UpdateComputeSubQuotaRequestSubQuotaInfoListParameter build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeSubQuotaRequestSubQuotaInfoListParameter self = new UpdateComputeSubQuotaRequestSubQuotaInfoListParameter();
            return TeaModel.build(map, self);
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setEnablePriority(Boolean enablePriority) {
            this.enablePriority = enablePriority;
            return this;
        }
        public Boolean getEnablePriority() {
            return this.enablePriority;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setForceReservedMin(Boolean forceReservedMin) {
            this.forceReservedMin = forceReservedMin;
            return this;
        }
        public Boolean getForceReservedMin() {
            return this.forceReservedMin;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setMaxCU(Long maxCU) {
            this.maxCU = maxCU;
            return this;
        }
        public Long getMaxCU() {
            return this.maxCU;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setMinCU(Long minCU) {
            this.minCU = minCU;
            return this;
        }
        public Long getMinCU() {
            return this.minCU;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setSchedulerType(String schedulerType) {
            this.schedulerType = schedulerType;
            return this;
        }
        public String getSchedulerType() {
            return this.schedulerType;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter setSingleJobCULimit(Long singleJobCULimit) {
            this.singleJobCULimit = singleJobCULimit;
            return this;
        }
        public Long getSingleJobCULimit() {
            return this.singleJobCULimit;
        }

    }

    public static class UpdateComputeSubQuotaRequestSubQuotaInfoList extends TeaModel {
        /**
         * <p>The nickname of the secondary quota. Nicknames in the same request must be unique.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_compute_batch</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The compute resource configuration of the secondary quota. The value of minCU cannot be greater than the value of maxCU for the same secondary quota, and the sum of minCU values of all secondary quotas cannot exceed the minCU value of the primary quota.</p>
         */
        @NameInMap("parameter")
        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter parameter;

        /**
         * <p>The quota type.</p>
         * 
         * <strong>example:</strong>
         * <p>FUXI_OFFLINE</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateComputeSubQuotaRequestSubQuotaInfoList build(java.util.Map<String, ?> map) throws Exception {
            UpdateComputeSubQuotaRequestSubQuotaInfoList self = new UpdateComputeSubQuotaRequestSubQuotaInfoList();
            return TeaModel.build(map, self);
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoList setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoList setParameter(UpdateComputeSubQuotaRequestSubQuotaInfoListParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public UpdateComputeSubQuotaRequestSubQuotaInfoListParameter getParameter() {
            return this.parameter;
        }

        public UpdateComputeSubQuotaRequestSubQuotaInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
