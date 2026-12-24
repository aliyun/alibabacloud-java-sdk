// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionVersionResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The snapshot and version information of the business filter for a specified version. For the version number, see VersionDTO.Version.</p>
     */
    @NameInMap("Data")
    public GetBizConditionVersionResponseBodyData data;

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
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetBizConditionVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionVersionResponseBody self = new GetBizConditionVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetBizConditionVersionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetBizConditionVersionResponseBody setData(GetBizConditionVersionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetBizConditionVersionResponseBodyData getData() {
        return this.data;
    }

    public GetBizConditionVersionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetBizConditionVersionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetBizConditionVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetBizConditionVersionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetBizConditionVersionResponseBodyDataBizConditionLogics extends TeaModel {
        /**
         * <p>The filter condition that includes data in statistics when met. For composite filters, you can view the relationships in the itemized logic tree.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
         */
        @NameInMap("AdjunctWordLogic")
        public String adjunctWordLogic;

        /**
         * <p>A legacy reserved field. This value is not mapped for the current itemized logic. To query referenced business filters, use ParentBizConditionIds or LogicSourceIds.</p>
         * 
         * <strong>example:</strong>
         * <p>701</p>
         */
        @NameInMap("AdjunctWordLogicId")
        public String adjunctWordLogicId;

        /**
         * <p>The business filter associated with the current logic. Pass this value as the Id parameter when calling GetBizCondition to query the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The nesting relationship of composite conditions, returned as a JSON string. Parse the string first, and then view the referenced filters and logical relationships by branch.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;relation&quot;:&quot;OR&quot;,&quot;subLogics&quot;:[{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ax&quot;,&quot;subLogics&quot;:[]},{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ay&quot;,&quot;subLogics&quot;:[]}]}</p>
         */
        @NameInMap("BizConditionLogicTreeJson")
        public String bizConditionLogicTreeJson;

        /**
         * <p>Distinguishes multiple computing logics of the same object. This value cannot be used as the ID of the object itself.</p>
         * 
         * <strong>example:</strong>
         * <p>223536</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The list of business filter IDs directly referenced by the computing logic. You can query each item by using GetBizCondition.</p>
         */
        @NameInMap("LogicSourceIds")
        public java.util.List<Long> logicSourceIds;

        /**
         * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The name of the source table used by the current computing logic. Combine this value with ModelProjectId for cross-project positioning.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The ProjectId used when querying the table referenced by this logic. This value may differ from the project to which the metric or filter belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ModelProjectId")
        public Long modelProjectId;

        /**
         * <p>The type of the source logical table. Valid values: DIM for dimension table, and DWD for fact table. This parameter is used to select the source details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The list of business filter IDs referenced by the composite logic. You can pass each ID as the Id parameter to GetBizCondition to query the condition.</p>
         */
        @NameInMap("ParentBizConditionIds")
        public java.util.List<Long> parentBizConditionIds;

        /**
         * <p>The computing period type. Valid values: 1 for day, 2 for hour, and 3 for minute. Select the corresponding computing logic based on the period.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read SourcePathAttribute on the business filter object.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedAttributes on the business filter object.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedFields on the business filter object.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static GetBizConditionVersionResponseBodyDataBizConditionLogics build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionVersionResponseBodyDataBizConditionLogics self = new GetBizConditionVersionResponseBodyDataBizConditionLogics();
            return TeaModel.build(map, self);
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setAdjunctWordLogicId(String adjunctWordLogicId) {
            this.adjunctWordLogicId = adjunctWordLogicId;
            return this;
        }
        public String getAdjunctWordLogicId() {
            return this.adjunctWordLogicId;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setBizConditionLogicTreeJson(String bizConditionLogicTreeJson) {
            this.bizConditionLogicTreeJson = bizConditionLogicTreeJson;
            return this;
        }
        public String getBizConditionLogicTreeJson() {
            return this.bizConditionLogicTreeJson;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setParentBizConditionIds(java.util.List<Long> parentBizConditionIds) {
            this.parentBizConditionIds = parentBizConditionIds;
            return this;
        }
        public java.util.List<Long> getParentBizConditionIds() {
            return this.parentBizConditionIds;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetBizConditionVersionResponseBodyDataBizConditionLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class GetBizConditionVersionResponseBodyDataBizEntity extends TeaModel {
        /**
         * <p>The flow instance identity associated after entering the approval flow. This value can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>The approval status, returned when an approval record exists. Valid values: INIT for initial, APPROVING for approving, AGREE for approved, REJECT for rejected, FAILED for failed, and REVOKE for revoked.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The user identifier of the business owner responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business division to which the entity belongs. This value can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business entity, used for display in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The identifier of the data domain to which the entity belongs. This value is used separately from the business division ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The user identifier of the data owner responsible for data management.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The description of the business meaning or usage instructions for the business entity. This value can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment event description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The unique identifier of the business entity within its scope.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user identifier of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name of the business entity. To display the Chinese name, use Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Valid values: SUBMITTED: Submitted. APPROVING: Under approval. PUBLISHED: Online. REJECT: Rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

        /**
         * <p>The user identifier of the person responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after a personnel change.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: Developing. 200: Publishing. 201: Published. For the online status, see OnlineStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>For business objects, valid values are NORMAL: Normal, ENUM: Enumeration, VIRTUAL: Virtual, and HIERARCHY: Hierarchy. For business activities, valid values are BIZ_EVENT: Event, BIZ_SNAPSHOT: Snapshot, and BIZ_PROCESS: Process.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>Valid values: BIZ_OBJECT: Business object. BIZ_PROCESS: Business activity. For specific subtypes, see SubdividedType.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetBizConditionVersionResponseBodyDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionVersionResponseBodyDataBizEntity self = new GetBizConditionVersionResponseBodyDataBizEntity();
            return TeaModel.build(map, self);
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetBizConditionVersionResponseBodyDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetBizConditionVersionResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. This abbreviation can be used to identify the data domain part in a name.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user identifier of the business owner responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business division to which the entity belongs. This value can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name used to display the data domain in the user interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user identifier of the data owner responsible for data management.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The business meaning or usage instructions of the data domain. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The Chinese path that includes the parent data domains.</p>
         * 
         * <strong>example:</strong>
         * <p>交易/支付</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The English path that includes the parent data domains.</p>
         * 
         * <strong>example:</strong>
         * <p>trade/payment</p>
         */
        @NameInMap("FullName")
        public String fullName;

        /**
         * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The unique identifier of the data domain within its scope.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user identifier of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name that identifies the data domain. To display the Chinese name, use Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user identifier of the person responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after a personnel change.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>Points to the direct parent when building the data domain hierarchy. The top level may not have a parent.</p>
         * 
         * <strong>example:</strong>
         * <p>102</p>
         */
        @NameInMap("ParentDataDomainId")
        public Long parentDataDomainId;

        /**
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetBizConditionVersionResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionVersionResponseBodyDataDataDomain self = new GetBizConditionVersionResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetBizConditionVersionResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetBizConditionVersionResponseBodyDataVersionDTO extends TeaModel {
        /**
         * <p>The change description provided when this version was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement payment definition</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Indicates whether this version has a publication record. You must still specify the version number to view the version content.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ExistPublished")
        public Boolean existPublished;

        /**
         * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The ID of the version record. Use ModelId and Version when querying the version details.</p>
         * 
         * <strong>example:</strong>
         * <p>902</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The modeling object ID corresponding to the current version. Pass this value as Id when querying the version details.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The value is BIZ_CONDITION, which indicates that the version is subject to business constraints.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_CONDITION</p>
         */
        @NameInMap("OneDataType")
        public String oneDataType;

        /**
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The identifier of the user who generated the version.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("UserId")
        public String userId;

        /**
         * <p>The display name of the user who generated the version.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("UserName")
        public String userName;

        /**
         * <p>If this version is selected, pass the field value as a string to the ModelVersion parameter of the corresponding version details API.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetBizConditionVersionResponseBodyDataVersionDTO build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionVersionResponseBodyDataVersionDTO self = new GetBizConditionVersionResponseBodyDataVersionDTO();
            return TeaModel.build(map, self);
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setExistPublished(Boolean existPublished) {
            this.existPublished = existPublished;
            return this;
        }
        public Boolean getExistPublished() {
            return this.existPublished;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setOneDataType(String oneDataType) {
            this.oneDataType = oneDataType;
            return this;
        }
        public String getOneDataType() {
            return this.oneDataType;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public GetBizConditionVersionResponseBodyDataVersionDTO setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetBizConditionVersionResponseBodyData extends TeaModel {
        /**
         * <p>The filter condition that includes data in statistics when met. For composite filters, you can view the relationships in the itemized logic tree.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
         */
        @NameInMap("AdjunctWordLogic")
        public String adjunctWordLogic;

        /**
         * <p>The filter logic organized by computing period. For basic filters, view the filter expression. For composite filters, view the parent filter ID and the composite logic tree.</p>
         */
        @NameInMap("BizConditionLogics")
        public java.util.List<GetBizConditionVersionResponseBodyDataBizConditionLogics> bizConditionLogics;

        /**
         * <p>The business filter type. Valid values: 0 for basic business filter, and 2 for composite business filter. In legacy data, 1 indicates a derived business filter.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("BizConditionType")
        public Integer bizConditionType;

        /**
         * <p>The information about the associated business entity. Type distinguishes between business objects and business activities, and SubdividedType provides the subdivided type.</p>
         */
        @NameInMap("BizEntity")
        public GetBizConditionVersionResponseBodyDataBizEntity bizEntity;

        /**
         * <p>The identifier of the associated business object or business activity. For the entity category, see BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>The entity category code in legacy records. This field may be empty. To distinguish between business objects and business activities, use BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizEntityType")
        public Long bizEntityType;

        /**
         * <p>The user identifier of the business owner responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The Chinese name used to display the business unit. To query the business unit, use BizUnitId.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The identifier of the business division to which the entity belongs. This value can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name used to display the business qualifier in the user interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>有效支付</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The information about the data domain to which the entity belongs, including the identifier and name of the current level and the identifier of the parent data domain. This information can be used to locate the business ownership.</p>
         */
        @NameInMap("DataDomain")
        public GetBizConditionVersionResponseBodyDataDataDomain dataDomain;

        /**
         * <p>The user identifier of the data owner responsible for data management.</p>
         * 
         * <strong>example:</strong>
         * <p>10003</p>
         */
        @NameInMap("DataOwner")
        public String dataOwner;

        /**
         * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>Records the business meaning or usage instructions of the business condition. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Valid payment description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The object ID used to query the details of the business condition. Pass this value to the Id parameter of GetBizCondition.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user identifier of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>Indicates whether calculation logic is configured. If the value is true, view the itemized logic by period. If the value is false, same-source queries may not have available groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The type of the source logical table. Valid values: DIM for dimension table, and DWD for fact table. This parameter is used to select the source details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The English name of the business condition. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ay</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user identifier of the person responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after a personnel change.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The display name of the project to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>交易开发项目</p>
         */
        @NameInMap("ProjectCn")
        public String projectCn;

        /**
         * <p>The ID of the project to which the object belongs. Pass this value together with Env when querying the object.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The English name of the project to which the object belongs. Use the corresponding project ID when calling the details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The project to which the source logical table belongs. Use this value together with ModelId when querying the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("SourceModelProjectId")
        public Long sourceModelProjectId;

        /**
         * <p>The source path and attribute name of the logical reference. This field can be empty if no path is involved.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The development status. Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: Developing.
         * Objects submitted in the development environment must be separately published to the production environment.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The list of attributes referenced in the calculation expression. This list is used to verify logical attribute dependencies.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of field names referenced in the calculation expression. The field names may contain the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        /**
         * <p>The version record selected for the current query. Version is the submitted version number, and ModelId is the modeling object ID.</p>
         */
        @NameInMap("VersionDTO")
        public GetBizConditionVersionResponseBodyDataVersionDTO versionDTO;

        public static GetBizConditionVersionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionVersionResponseBodyData self = new GetBizConditionVersionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetBizConditionVersionResponseBodyData setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public GetBizConditionVersionResponseBodyData setBizConditionLogics(java.util.List<GetBizConditionVersionResponseBodyDataBizConditionLogics> bizConditionLogics) {
            this.bizConditionLogics = bizConditionLogics;
            return this;
        }
        public java.util.List<GetBizConditionVersionResponseBodyDataBizConditionLogics> getBizConditionLogics() {
            return this.bizConditionLogics;
        }

        public GetBizConditionVersionResponseBodyData setBizConditionType(Integer bizConditionType) {
            this.bizConditionType = bizConditionType;
            return this;
        }
        public Integer getBizConditionType() {
            return this.bizConditionType;
        }

        public GetBizConditionVersionResponseBodyData setBizEntity(GetBizConditionVersionResponseBodyDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public GetBizConditionVersionResponseBodyDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public GetBizConditionVersionResponseBodyData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public GetBizConditionVersionResponseBodyData setBizEntityType(Long bizEntityType) {
            this.bizEntityType = bizEntityType;
            return this;
        }
        public Long getBizEntityType() {
            return this.bizEntityType;
        }

        public GetBizConditionVersionResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionVersionResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionVersionResponseBodyData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetBizConditionVersionResponseBodyData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionVersionResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionVersionResponseBodyData setDataDomain(GetBizConditionVersionResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetBizConditionVersionResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetBizConditionVersionResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionVersionResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionVersionResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionVersionResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionVersionResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionVersionResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionVersionResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionVersionResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionVersionResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetBizConditionVersionResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetBizConditionVersionResponseBodyData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetBizConditionVersionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionVersionResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionVersionResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionVersionResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionVersionResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionVersionResponseBodyData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetBizConditionVersionResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetBizConditionVersionResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetBizConditionVersionResponseBodyData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public GetBizConditionVersionResponseBodyData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetBizConditionVersionResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetBizConditionVersionResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetBizConditionVersionResponseBodyData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetBizConditionVersionResponseBodyData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

        public GetBizConditionVersionResponseBodyData setVersionDTO(GetBizConditionVersionResponseBodyDataVersionDTO versionDTO) {
            this.versionDTO = versionDTO;
            return this;
        }
        public GetBizConditionVersionResponseBodyDataVersionDTO getVersionDTO() {
            return this.versionDTO;
        }

    }

}
