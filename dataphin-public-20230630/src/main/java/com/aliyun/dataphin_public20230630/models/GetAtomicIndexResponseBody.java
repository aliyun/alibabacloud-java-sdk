// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The atomic metric details.</p>
     */
    @NameInMap("Data")
    public GetAtomicIndexResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the backend.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAtomicIndexResponseBody self = new GetAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAtomicIndexResponseBody setData(GetAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public GetAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAtomicIndexResponseBodyDataAtomicIndexLogics extends TeaModel {
        /**
         * <p>The ID of the associated atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("AtomIndexId")
        public Long atomIndexId;

        /**
         * <p>The calculation logic of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("AtomIndexLogic")
        public String atomIndexLogic;

        /**
         * <p>The calculation logic of the atomic metric represented by the business unit and name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("AtomIndexLogicByBizUnitAndName")
        public String atomIndexLogicByBizUnitAndName;

        /**
         * <p>The calculation logic of the atomic metric represented by the name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("AtomIndexLogicByName")
        public String atomIndexLogicByName;

        /**
         * <p>The name of the time column for the business process.</p>
         * 
         * <strong>example:</strong>
         * <p>col01</p>
         */
        @NameInMap("BizProcessTimeColumnName")
        public String bizProcessTimeColumnName;

        /**
         * <p>The ID of the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>12791683</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the calculation logic is accumulative.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The list of source IDs for the calculation logic.</p>
         */
        @NameInMap("LogicSourceIds")
        public java.util.List<Long> logicSourceIds;

        /**
         * <p>The ID of the source model for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>1978</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The name of the source model for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>tf-testacc-name82671</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The ID of the project to which the source model of the calculation logic belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>2928938</p>
         */
        @NameInMap("ModelProjectId")
        public Long modelProjectId;

        /**
         * <p>The type of the source model for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>55</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The list of parent atomic metric IDs.</p>
         */
        @NameInMap("ParentAtomicIndexIds")
        public java.util.List<Long> parentAtomicIndexIds;

        /**
         * <p>The code of the period type corresponding to the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>The source attribute path of the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The ID of the time column for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>302</p>
         */
        @NameInMap("TimeColumn")
        public Long timeColumn;

        /**
         * <p>The name of the time column for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_time</p>
         */
        @NameInMap("TimeColumnName")
        public String timeColumnName;

        /**
         * <p>The format of the time column for the calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("TimeFormat")
        public String timeFormat;

        /**
         * <p>The list of attributes used by the calculation logic.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of fields used by the calculation logic.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static GetAtomicIndexResponseBodyDataAtomicIndexLogics build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexResponseBodyDataAtomicIndexLogics self = new GetAtomicIndexResponseBodyDataAtomicIndexLogics();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setAtomIndexLogicByBizUnitAndName(String atomIndexLogicByBizUnitAndName) {
            this.atomIndexLogicByBizUnitAndName = atomIndexLogicByBizUnitAndName;
            return this;
        }
        public String getAtomIndexLogicByBizUnitAndName() {
            return this.atomIndexLogicByBizUnitAndName;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setAtomIndexLogicByName(String atomIndexLogicByName) {
            this.atomIndexLogicByName = atomIndexLogicByName;
            return this;
        }
        public String getAtomIndexLogicByName() {
            return this.atomIndexLogicByName;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setBizProcessTimeColumnName(String bizProcessTimeColumnName) {
            this.bizProcessTimeColumnName = bizProcessTimeColumnName;
            return this;
        }
        public String getBizProcessTimeColumnName() {
            return this.bizProcessTimeColumnName;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setParentAtomicIndexIds(java.util.List<Long> parentAtomicIndexIds) {
            this.parentAtomicIndexIds = parentAtomicIndexIds;
            return this;
        }
        public java.util.List<Long> getParentAtomicIndexIds() {
            return this.parentAtomicIndexIds;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setTimeColumn(Long timeColumn) {
            this.timeColumn = timeColumn;
            return this;
        }
        public Long getTimeColumn() {
            return this.timeColumn;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setTimeColumnName(String timeColumnName) {
            this.timeColumnName = timeColumnName;
            return this;
        }
        public String getTimeColumnName() {
            return this.timeColumnName;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetAtomicIndexResponseBodyDataAtomicIndexLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class GetAtomicIndexResponseBodyDataBizEntity extends TeaModel {
        /**
         * <p>The approval process ID.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>The approval status.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The identifier of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The name of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The ID of the associated business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the data domain to which the business entity belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The identifier of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The name of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The description of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment event description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The last modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The ID of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The identifier of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The name of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The name of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The online status of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

        /**
         * <p>The identifier of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The name of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The identifier of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The name of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The status code of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivided type of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>The ID of the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAtomicIndexResponseBodyDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexResponseBodyDataBizEntity self = new GetAtomicIndexResponseBodyDataBizEntity();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexResponseBodyDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetAtomicIndexResponseBodyDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetAtomicIndexResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The abbreviation of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The identifier of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The name of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The ID of the associated business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The identifier of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The name of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The description of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The full Chinese name of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>交易/支付</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The full name of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>trade/payment</p>
         */
        @NameInMap("FullName")
        public String fullName;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The last modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The data domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The identifier of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The name of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The name of the data endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The identifier of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The name of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The identifier of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The name of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The ID of the parent data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>102</p>
         */
        @NameInMap("ParentDataDomainId")
        public Long parentDataDomainId;

        /**
         * <p>The ID of the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetAtomicIndexResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexResponseBodyDataDataDomain self = new GetAtomicIndexResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetAtomicIndexResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The approval ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ApprovalProcessId")
        public Long approvalProcessId;

        /**
         * <p>The approval status.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The calculation logic of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("AtomIndexLogic")
        public String atomIndexLogic;

        /**
         * <p>The atomic metric type. Valid values: PROTO (atomic metric) and DERIVED (derived atomic metric).</p>
         * 
         * <strong>example:</strong>
         * <p>PROTO</p>
         */
        @NameInMap("AtomIndexType")
        public String atomIndexType;

        /**
         * <p>The list of calculation logics for each period of the atomic metric.</p>
         */
        @NameInMap("AtomicIndexLogics")
        public java.util.List<GetAtomicIndexResponseBodyDataAtomicIndexLogics> atomicIndexLogics;

        /**
         * <p>The business entity to which the atomic metric belongs.</p>
         */
        @NameInMap("BizEntity")
        public GetAtomicIndexResponseBodyDataBizEntity bizEntity;

        /**
         * <p>The ID of the associated business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>The identifier of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The name of the business owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The Chinese name of the associated business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The ID of the associated business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The name of the associated business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>trade</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>The Chinese name of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>支付笔数</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The data domain to which the atomic metric belongs.</p>
         */
        @NameInMap("DataDomain")
        public GetAtomicIndexResponseBodyDataDataDomain dataDomain;

        /**
         * <p>The identifier of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The name of the data owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The data type of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The description of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of payment count</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The last modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The ID of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the atomic metric is accumulative.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The identifier of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The name of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The compute logic switch.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>The ID of the source model.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The type of the source model.</p>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The name of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The identifier of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The name of the O&amp;M owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The identifier of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The name of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The list of parent atomic metric IDs.</p>
         */
        @NameInMap("ParentIds")
        public java.util.List<Long> parentIds;

        /**
         * <p>The list of period type codes for the atomic metric.</p>
         */
        @NameInMap("PeriodTypes")
        public java.util.List<Integer> periodTypes;

        /**
         * <p>The Chinese name of the associated project.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction development project</p>
         */
        @NameInMap("ProjectCn")
        public String projectCn;

        /**
         * <p>The ID of the associated project.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The name of the associated project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The ID of the project to which the source model belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("SourceModelProjectId")
        public Long sourceModelProjectId;

        /**
         * <p>The source attribute path.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The status code of the atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The ID of the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The attribute ID of the time column.</p>
         * 
         * <strong>example:</strong>
         * <p>302</p>
         */
        @NameInMap("TimeColAttributeId")
        public Long timeColAttributeId;

        /**
         * <p>The format of the time column.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("TimeColFormat")
        public String timeColFormat;

        /**
         * <p>The ID of the measurement unit.</p>
         * 
         * <strong>example:</strong>
         * <p>8010</p>
         */
        @NameInMap("UnitId")
        public Long unitId;

        /**
         * <p>The name of the measurement unit.</p>
         * 
         * <strong>example:</strong>
         * <p>Yuan</p>
         */
        @NameInMap("UnitName")
        public String unitName;

        /**
         * <p>The measurement unit type code.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnitType")
        public Long unitType;

        /**
         * <p>The list of attributes used by the atomic metric.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of fields used by the atomic metric.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static GetAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexResponseBodyData self = new GetAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexResponseBodyData setApprovalProcessId(Long approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public Long getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetAtomicIndexResponseBodyData setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetAtomicIndexResponseBodyData setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public GetAtomicIndexResponseBodyData setAtomIndexType(String atomIndexType) {
            this.atomIndexType = atomIndexType;
            return this;
        }
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        public GetAtomicIndexResponseBodyData setAtomicIndexLogics(java.util.List<GetAtomicIndexResponseBodyDataAtomicIndexLogics> atomicIndexLogics) {
            this.atomicIndexLogics = atomicIndexLogics;
            return this;
        }
        public java.util.List<GetAtomicIndexResponseBodyDataAtomicIndexLogics> getAtomicIndexLogics() {
            return this.atomicIndexLogics;
        }

        public GetAtomicIndexResponseBodyData setBizEntity(GetAtomicIndexResponseBodyDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public GetAtomicIndexResponseBodyDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public GetAtomicIndexResponseBodyData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public GetAtomicIndexResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexResponseBodyData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetAtomicIndexResponseBodyData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexResponseBodyData setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public GetAtomicIndexResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexResponseBodyData setDataDomain(GetAtomicIndexResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetAtomicIndexResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetAtomicIndexResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexResponseBodyData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetAtomicIndexResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexResponseBodyData setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public GetAtomicIndexResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetAtomicIndexResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetAtomicIndexResponseBodyData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetAtomicIndexResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexResponseBodyData setParentIds(java.util.List<Long> parentIds) {
            this.parentIds = parentIds;
            return this;
        }
        public java.util.List<Long> getParentIds() {
            return this.parentIds;
        }

        public GetAtomicIndexResponseBodyData setPeriodTypes(java.util.List<Integer> periodTypes) {
            this.periodTypes = periodTypes;
            return this;
        }
        public java.util.List<Integer> getPeriodTypes() {
            return this.periodTypes;
        }

        public GetAtomicIndexResponseBodyData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetAtomicIndexResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetAtomicIndexResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetAtomicIndexResponseBodyData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public GetAtomicIndexResponseBodyData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetAtomicIndexResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetAtomicIndexResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetAtomicIndexResponseBodyData setTimeColAttributeId(Long timeColAttributeId) {
            this.timeColAttributeId = timeColAttributeId;
            return this;
        }
        public Long getTimeColAttributeId() {
            return this.timeColAttributeId;
        }

        public GetAtomicIndexResponseBodyData setTimeColFormat(String timeColFormat) {
            this.timeColFormat = timeColFormat;
            return this;
        }
        public String getTimeColFormat() {
            return this.timeColFormat;
        }

        public GetAtomicIndexResponseBodyData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public GetAtomicIndexResponseBodyData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public GetAtomicIndexResponseBodyData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

        public GetAtomicIndexResponseBodyData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetAtomicIndexResponseBodyData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

}
