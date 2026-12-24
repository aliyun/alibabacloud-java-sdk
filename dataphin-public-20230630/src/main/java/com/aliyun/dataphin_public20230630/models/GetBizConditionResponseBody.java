// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The details of the business condition queried. The content is determined by Env and QueryDraft.</p>
     */
    @NameInMap("Data")
    public GetBizConditionResponseBodyData data;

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

    public static GetBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionResponseBody self = new GetBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetBizConditionResponseBody setData(GetBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetBizConditionResponseBodyData getData() {
        return this.data;
    }

    public GetBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetBizConditionResponseBodyDataBizConditionLogics extends TeaModel {
        /**
         * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree for relationships.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
         */
        @NameInMap("AdjunctWordLogic")
        public String adjunctWordLogic;

        /**
         * <p>A legacy reserved field. This value is not mapped for the current itemized logic. To query referenced business conditions, use ParentBizConditionIds or LogicSourceIds.</p>
         * 
         * <strong>example:</strong>
         * <p>701</p>
         */
        @NameInMap("AdjunctWordLogicId")
        public String adjunctWordLogicId;

        /**
         * <p>The business condition associated with the current logic. Pass this value as the Id parameter to GetBizCondition when querying conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The nested relationship of composite conditions, returned as a JSON string. Parse it first, and then view the referenced conditions and logical relationships by branch.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;relation&quot;:&quot;OR&quot;,&quot;subLogics&quot;:[{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ax&quot;,&quot;subLogics&quot;:[]},{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ay&quot;,&quot;subLogics&quot;:[]}]}</p>
         */
        @NameInMap("BizConditionLogicTreeJson")
        public String bizConditionLogicTreeJson;

        /**
         * <p>Distinguishes multiple calculation logics of the same object. This cannot be used as the ID of the object itself.</p>
         * 
         * <strong>example:</strong>
         * <p>223536</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The list of business condition IDs directly referenced by the calculation logic. You can query each item by using GetBizCondition.</p>
         */
        @NameInMap("LogicSourceIds")
        public java.util.List<Long> logicSourceIds;

        /**
         * <p>Select GetDimTable or GetFactTable based on ModelType and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The name of the source table used by the current calculation logic. Combine with ModelProjectId for cross-project positioning.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The ProjectId used when querying the table referenced by this logic. This may differ from the project to which the metric or condition belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ModelProjectId")
        public Long modelProjectId;

        /**
         * <p>DIM indicates a dimension table, and DWD indicates a fact table. Used to select the source details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The list of business condition IDs referenced by the composite logic. You can pass each item as the Id parameter to GetBizCondition to query the condition.</p>
         */
        @NameInMap("ParentBizConditionIds")
        public java.util.List<Long> parentBizConditionIds;

        /**
         * <p>1 indicates day, 2 indicates hour, and 3 indicates minute. Select the corresponding calculation logic based on the period.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read SourcePathAttribute on the business condition object.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedAttributes on the business condition object.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>A legacy field. This value is not populated for the current itemized logic. To view overall dependencies, read UsedFields on the business condition object.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static GetBizConditionResponseBodyDataBizConditionLogics build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionResponseBodyDataBizConditionLogics self = new GetBizConditionResponseBodyDataBizConditionLogics();
            return TeaModel.build(map, self);
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setAdjunctWordLogicId(String adjunctWordLogicId) {
            this.adjunctWordLogicId = adjunctWordLogicId;
            return this;
        }
        public String getAdjunctWordLogicId() {
            return this.adjunctWordLogicId;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setBizConditionLogicTreeJson(String bizConditionLogicTreeJson) {
            this.bizConditionLogicTreeJson = bizConditionLogicTreeJson;
            return this;
        }
        public String getBizConditionLogicTreeJson() {
            return this.bizConditionLogicTreeJson;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setParentBizConditionIds(java.util.List<Long> parentBizConditionIds) {
            this.parentBizConditionIds = parentBizConditionIds;
            return this;
        }
        public java.util.List<Long> getParentBizConditionIds() {
            return this.parentBizConditionIds;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetBizConditionResponseBodyDataBizConditionLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class GetBizConditionResponseBodyDataBizEntity extends TeaModel {
        /**
         * <p>The flow instance identity associated after entering the approval flow. This can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>Returned when an approval record exists. Valid values: INIT: Initial. APPROVING: Approving. AGREE: Approved. REJECT: Rejected. FAILED: Failed. REVOKE: Revoked.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("ApprovalStatus")
        public String approvalStatus;

        /**
         * <p>The identifier of the user responsible for the business caliber.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business unit to which it belongs. This can be used to limit the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>Used to display the business entity in the UI. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>Used to identify the data domain to which it belongs. This is used separately from the business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The identifier of the user responsible for data management.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>Records the business meaning or usage instructions of the business entity. This can be empty if not filled in.</p>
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
         * <p>The identifier of the user who last modified this record.</p>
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
         * <p>Sample user</p>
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
         * <p>The online status. Valid values: SUBMITTED: Submitted. APPROVING: Under approval. PUBLISHED: Online. REJECT: Rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

        /**
         * <p>The user identifier of the owner responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for the record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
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
         * <p>The display name of the owner for the record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The status of the business entity. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: Developing. 200: Publishing. 201: Published. For the online status, refer to OnlineStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivided type of the entity. Business objects include NORMAL, ENUM, VIRTUAL, and HIERARCHY. Business activities include BIZ_EVENT, BIZ_SNAPSHOT, and BIZ_PROCESS.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>The identifier of the tenant to which the record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type of the business entity. BIZ_OBJECT indicates a business object, and BIZ_PROCESS indicates a business activity. For specific subtypes, refer to SubdividedType.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetBizConditionResponseBodyDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionResponseBodyDataBizEntity self = new GetBizConditionResponseBodyDataBizEntity();
            return TeaModel.build(map, self);
        }

        public GetBizConditionResponseBodyDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetBizConditionResponseBodyDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetBizConditionResponseBodyDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionResponseBodyDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionResponseBodyDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionResponseBodyDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionResponseBodyDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetBizConditionResponseBodyDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionResponseBodyDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionResponseBodyDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionResponseBodyDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionResponseBodyDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionResponseBodyDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionResponseBodyDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionResponseBodyDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionResponseBodyDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionResponseBodyDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetBizConditionResponseBodyDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionResponseBodyDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionResponseBodyDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionResponseBodyDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionResponseBodyDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetBizConditionResponseBodyDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetBizConditionResponseBodyDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetBizConditionResponseBodyDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetBizConditionResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. This can be used to identify the data domain part in a name.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The identifier of the user responsible for the business caliber.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business unit to which it belongs. This can be used to limit the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the data domain for display in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The identifier of the user responsible for data management.</p>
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
         * <p>Sample user</p>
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
         * <p>The Chinese path that includes the names of parent data domains.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction/Payment</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The English path that includes the names of parent data domains.</p>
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
         * <p>The identifier of the user who last modified this record.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name of the data domain. To display the Chinese name, use Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user identifier of the owner responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for the record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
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
         * <p>The display name of the owner for the record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The ID of the direct parent data domain in the data domain hierarchy. Top-level domains may not have a parent.</p>
         * 
         * <strong>example:</strong>
         * <p>102</p>
         */
        @NameInMap("ParentDataDomainId")
        public Long parentDataDomainId;

        /**
         * <p>The identifier of the tenant to which the record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetBizConditionResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionResponseBodyDataDataDomain self = new GetBizConditionResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetBizConditionResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetBizConditionResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetBizConditionResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetBizConditionResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetBizConditionResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree for relationships.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
         */
        @NameInMap("AdjunctWordLogic")
        public String adjunctWordLogic;

        /**
         * <p>The condition logic organized by calculation period. For basic conditions, view the filter expression. For composite conditions, view the parent condition ID and the composite logic tree.</p>
         */
        @NameInMap("BizConditionLogics")
        public java.util.List<GetBizConditionResponseBodyDataBizConditionLogics> bizConditionLogics;

        /**
         * <p>0 indicates a basic business condition, and 2 indicates a composite business condition. In legacy data, 1 indicates a derived business condition.</p>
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
        public GetBizConditionResponseBodyDataBizEntity bizEntity;

        /**
         * <p>The identifier of the associated business object or business activity. For the entity type, refer to BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>The entity classification code in legacy records. This field may be empty. To distinguish between business objects and business activities, use BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizEntityType")
        public Long bizEntityType;

        /**
         * <p>The identifier of the user responsible for the business caliber.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The Chinese name of the business unit for display purposes. To query, use BizUnitId.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The identifier of the business unit to which it belongs. This can be used to limit the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business qualifier for display in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Valid payment</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The information about the data domain to which the entity belongs, including the identifier and name of the current level and the identifier of the parent data domain. This can be used to determine business ownership.</p>
         */
        @NameInMap("DataDomain")
        public GetBizConditionResponseBodyDataDataDomain dataDomain;

        /**
         * <p>The identifier of the user responsible for data management.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The description of the business condition, which records its business meaning or usage instructions. This field can be left empty.</p>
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
         * <p>The identifier of the user who last modified this record.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>Specifies whether compute logic is configured. If the value is true, view the itemized logic by period. If the value is false, homogeneous queries may not have available groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>Select GetDimTable or GetFactTable based on ModelType and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>DIM indicates a dimension table, and DWD indicates a fact table. Used to select the source details API operation.</p>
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
         * <p>The user identifier of the owner responsible for daily O&amp;M.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for the record. To identify the user, use OpsOwner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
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
         * <p>The display name of the owner for the record. To identify the user, use Owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The display name of the project to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction development project</p>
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
         * <p>The English name of the project to which the object belongs. Use the corresponding project ID when calling the detail operation.</p>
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
         * <p>The identifier of the tenant to which the record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The list of attributes referenced in the compute expression. This is used to verify logical attribute dependencies.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of field names referenced in the compute expression. The field names may include the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static GetBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetBizConditionResponseBodyData self = new GetBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetBizConditionResponseBodyData setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public GetBizConditionResponseBodyData setBizConditionLogics(java.util.List<GetBizConditionResponseBodyDataBizConditionLogics> bizConditionLogics) {
            this.bizConditionLogics = bizConditionLogics;
            return this;
        }
        public java.util.List<GetBizConditionResponseBodyDataBizConditionLogics> getBizConditionLogics() {
            return this.bizConditionLogics;
        }

        public GetBizConditionResponseBodyData setBizConditionType(Integer bizConditionType) {
            this.bizConditionType = bizConditionType;
            return this;
        }
        public Integer getBizConditionType() {
            return this.bizConditionType;
        }

        public GetBizConditionResponseBodyData setBizEntity(GetBizConditionResponseBodyDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public GetBizConditionResponseBodyDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public GetBizConditionResponseBodyData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public GetBizConditionResponseBodyData setBizEntityType(Long bizEntityType) {
            this.bizEntityType = bizEntityType;
            return this;
        }
        public Long getBizEntityType() {
            return this.bizEntityType;
        }

        public GetBizConditionResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetBizConditionResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetBizConditionResponseBodyData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetBizConditionResponseBodyData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetBizConditionResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetBizConditionResponseBodyData setDataDomain(GetBizConditionResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetBizConditionResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetBizConditionResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetBizConditionResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetBizConditionResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetBizConditionResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetBizConditionResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetBizConditionResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetBizConditionResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetBizConditionResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetBizConditionResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetBizConditionResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetBizConditionResponseBodyData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetBizConditionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetBizConditionResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetBizConditionResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetBizConditionResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetBizConditionResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetBizConditionResponseBodyData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetBizConditionResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetBizConditionResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetBizConditionResponseBodyData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public GetBizConditionResponseBodyData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetBizConditionResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetBizConditionResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetBizConditionResponseBodyData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetBizConditionResponseBodyData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

}
