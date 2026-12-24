// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListBizConditionResponseBody extends TeaModel {
    /**
     * <p>The error code. OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results of business conditions. The record list is in Data.Data, and the total count is in Data.TotalCount.</p>
     */
    @NameInMap("Data")
    public ListBizConditionResponseBodyData data;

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

    public static ListBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListBizConditionResponseBody self = new ListBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public ListBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListBizConditionResponseBody setData(ListBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListBizConditionResponseBodyData getData() {
        return this.data;
    }

    public ListBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListBizConditionResponseBodyDataDataBizConditionLogics extends TeaModel {
        /**
         * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree to view the relationships.</p>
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
         * <p>The business condition associated with the current logic. Pass this value as the Id parameter to GetBizCondition when querying the condition.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The nested relationships of composite conditions, returned as a JSON string. Parse the string first, and then view the referenced conditions and logical relationships by branch.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;relation&quot;:&quot;OR&quot;,&quot;subLogics&quot;:[{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ax&quot;,&quot;subLogics&quot;:[]},{&quot;relation&quot;:&quot;EXPRESSION&quot;,&quot;bizConditionName&quot;:&quot;c21c3ac0ay&quot;,&quot;subLogics&quot;:[]}]}</p>
         */
        @NameInMap("BizConditionLogicTreeJson")
        public String bizConditionLogicTreeJson;

        /**
         * <p>The ID used to distinguish multiple computing logics of the same object. This cannot be used as the ID of the object itself.</p>
         * 
         * <strong>example:</strong>
         * <p>223536</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The list of business condition IDs directly referenced by the computing logic. You can query each item by using GetBizCondition.</p>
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
         * <p>The name of the source table used by the current computing logic. Combine this with ModelProjectId for location across projects.</p>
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
         * <p>The type of the source logical table. DIM indicates a dimension table, and DWD indicates a fact table. This is used to select the source details operation.</p>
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
         * <p>The computing period type. Valid values:</p>
         * <ul>
         * <li>1: Day.</li>
         * <li>2: Hour.</li>
         * <li>3: Minute.
         * Select the corresponding computing logic based on the period.</li>
         * </ul>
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

        public static ListBizConditionResponseBodyDataDataBizConditionLogics build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionResponseBodyDataDataBizConditionLogics self = new ListBizConditionResponseBodyDataDataBizConditionLogics();
            return TeaModel.build(map, self);
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setAdjunctWordLogicId(String adjunctWordLogicId) {
            this.adjunctWordLogicId = adjunctWordLogicId;
            return this;
        }
        public String getAdjunctWordLogicId() {
            return this.adjunctWordLogicId;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setBizConditionLogicTreeJson(String bizConditionLogicTreeJson) {
            this.bizConditionLogicTreeJson = bizConditionLogicTreeJson;
            return this;
        }
        public String getBizConditionLogicTreeJson() {
            return this.bizConditionLogicTreeJson;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setParentBizConditionIds(java.util.List<Long> parentBizConditionIds) {
            this.parentBizConditionIds = parentBizConditionIds;
            return this;
        }
        public java.util.List<Long> getParentBizConditionIds() {
            return this.parentBizConditionIds;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public ListBizConditionResponseBodyDataDataBizConditionLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class ListBizConditionResponseBodyDataDataBizEntity extends TeaModel {
        /**
         * <p>The instance identity of the flow associated after entering the approval flow. This can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>The approval status, returned when an approval record exists. Valid values:</p>
         * <ul>
         * <li>INIT: Initial.</li>
         * <li>APPROVING: Approving.</li>
         * <li>AGREE: Approved.</li>
         * <li>REJECT: Rejected.</li>
         * <li>FAILED: Failed.</li>
         * <li>REVOKE: Revoked.</li>
         * </ul>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business entity used for display in the interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The identifier of the data domain to which the entity belongs. This is used separately from the business segment ID.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The business meaning or usage instructions of the business entity. This can be empty if not filled in.</p>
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
         * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name that identifies the business entity. To display the Chinese name, use Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The online status. Valid values:</p>
         * <ul>
         * <li>SUBMITTED: Submitted.</li>
         * <li>APPROVING: Under approval.</li>
         * <li>PUBLISHED: Online.</li>
         * <li>REJECT: Rejected.</li>
         * </ul>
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
         * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The status of the business entity. Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: Developing.</li>
         * <li>200: Publishing.</li>
         * <li>201: Published.
         * For the online status, see OnlineStatus.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivided type of the entity. For business objects, valid values are NORMAL (Normal), ENUM (Enumeration), VIRTUAL (Virtual), and HIERARCHY (Hierarchy). For business activities, valid values are BIZ_EVENT (Event), BIZ_SNAPSHOT (Snapshot), and BIZ_PROCESS (Process).</p>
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
         * <p>The category of the business entity. Valid values:</p>
         * <ul>
         * <li>BIZ_OBJECT: Business object.</li>
         * <li>BIZ_PROCESS: Business activity.
         * For specific subtypes, see SubdividedType.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListBizConditionResponseBodyDataDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionResponseBodyDataDataBizEntity self = new ListBizConditionResponseBodyDataDataBizEntity();
            return TeaModel.build(map, self);
        }

        public ListBizConditionResponseBodyDataDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public ListBizConditionResponseBodyDataDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListBizConditionResponseBodyDataDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. This can be used to identify the data domain part in naming.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name used to display the data domain in the interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The business meaning or usage instructions of the data domain. This field can be empty if not filled in.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The Chinese path that includes the name of the parent data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction/Payment</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The English path that includes the name of the parent data domain.</p>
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
         * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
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
         * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The ID of the direct parent data domain in a data domain hierarchy. Top-level data domains may not have a parent.</p>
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

        public static ListBizConditionResponseBodyDataDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionResponseBodyDataDataDataDomain self = new ListBizConditionResponseBodyDataDataDataDomain();
            return TeaModel.build(map, self);
        }

        public ListBizConditionResponseBodyDataDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public ListBizConditionResponseBodyDataDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListBizConditionResponseBodyDataData extends TeaModel {
        /**
         * <p>The filter condition applied to statistics when met. For composite conditions, refer to the itemized logic tree to view the relationships.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.rpc_amount&gt;0</p>
         */
        @NameInMap("AdjunctWordLogic")
        public String adjunctWordLogic;

        /**
         * <p>The condition logic organized by computing period. For basic conditions, view the filter expression. For composite conditions, view the parent condition ID and the composite logic tree.</p>
         */
        @NameInMap("BizConditionLogics")
        public java.util.List<ListBizConditionResponseBodyDataDataBizConditionLogics> bizConditionLogics;

        /**
         * <p>The business condition type. Valid values:</p>
         * <ul>
         * <li>0: Basic business condition.</li>
         * <li>2: Composite business condition.
         * In legacy data, 1 indicates a derived business condition.</li>
         * </ul>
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
        public ListBizConditionResponseBodyDataDataBizEntity bizEntity;

        /**
         * <p>The identifier of the associated business object or business activity. For the entity category, see BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>The entity category code in legacy records. This field may be empty. To distinguish between business objects and business activities, read BizEntity.Type.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("BizOwnerName")
        public String bizOwnerName;

        /**
         * <p>The Chinese name used to display the business unit to which the entity belongs. Use BizUnitId for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The identifier of the business segment to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name used to display the business modifier in the interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Valid payment</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The information about the data domain to which the entity belongs, including the identifier and name of the current level and the identifier of the parent data domain. This can be used to locate the business ownership.</p>
         */
        @NameInMap("DataDomain")
        public ListBizConditionResponseBodyDataDataDataDomain dataDomain;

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
         * <p>Sample user</p>
         */
        @NameInMap("DataOwnerName")
        public String dataOwnerName;

        /**
         * <p>The business meaning or usage instructions of the business qualifier. This field can be empty if not specified.</p>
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
         * <p>The object ID used to query the details of the business qualifier. Pass this value to the Id parameter of GetBizCondition.</p>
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
         * <p>The display name of the last modifier of the record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>Specifies whether calculation logic is configured. If the value is true, view the itemized logic by period. If the value is false, queries from the same source may not have available groups.</p>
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
         * <p>The type of the source logical table. DIM indicates a dimension table, and DWD indicates a fact table. This is used to select the source details operation.</p>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The English name of the business qualifier. To display the Chinese name, read the Cn field.</p>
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
         * <p>The display name of the O&amp;M owner of the record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner of the record. Use Owner to identify the user.</p>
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
         * <p>The development status. Valid values: 0: Draft, 1: Submitting, 2: Submitted, and 100: Developing. Objects submitted in the development environment must be separately published to the production environment.</p>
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
         * <p>The list of attributes referenced by the calculation expression. This list is used to verify logical attribute dependencies.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of field names referenced by the calculation expression. The field names may contain the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static ListBizConditionResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionResponseBodyDataData self = new ListBizConditionResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListBizConditionResponseBodyDataData setAdjunctWordLogic(String adjunctWordLogic) {
            this.adjunctWordLogic = adjunctWordLogic;
            return this;
        }
        public String getAdjunctWordLogic() {
            return this.adjunctWordLogic;
        }

        public ListBizConditionResponseBodyDataData setBizConditionLogics(java.util.List<ListBizConditionResponseBodyDataDataBizConditionLogics> bizConditionLogics) {
            this.bizConditionLogics = bizConditionLogics;
            return this;
        }
        public java.util.List<ListBizConditionResponseBodyDataDataBizConditionLogics> getBizConditionLogics() {
            return this.bizConditionLogics;
        }

        public ListBizConditionResponseBodyDataData setBizConditionType(Integer bizConditionType) {
            this.bizConditionType = bizConditionType;
            return this;
        }
        public Integer getBizConditionType() {
            return this.bizConditionType;
        }

        public ListBizConditionResponseBodyDataData setBizEntity(ListBizConditionResponseBodyDataDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public ListBizConditionResponseBodyDataDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public ListBizConditionResponseBodyDataData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public ListBizConditionResponseBodyDataData setBizEntityType(Long bizEntityType) {
            this.bizEntityType = bizEntityType;
            return this;
        }
        public Long getBizEntityType() {
            return this.bizEntityType;
        }

        public ListBizConditionResponseBodyDataData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListBizConditionResponseBodyDataData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListBizConditionResponseBodyDataData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public ListBizConditionResponseBodyDataData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListBizConditionResponseBodyDataData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListBizConditionResponseBodyDataData setDataDomain(ListBizConditionResponseBodyDataDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public ListBizConditionResponseBodyDataDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public ListBizConditionResponseBodyDataData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListBizConditionResponseBodyDataData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListBizConditionResponseBodyDataData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListBizConditionResponseBodyDataData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListBizConditionResponseBodyDataData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListBizConditionResponseBodyDataData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListBizConditionResponseBodyDataData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListBizConditionResponseBodyDataData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListBizConditionResponseBodyDataData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public ListBizConditionResponseBodyDataData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListBizConditionResponseBodyDataData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public ListBizConditionResponseBodyDataData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListBizConditionResponseBodyDataData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListBizConditionResponseBodyDataData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListBizConditionResponseBodyDataData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListBizConditionResponseBodyDataData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListBizConditionResponseBodyDataData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public ListBizConditionResponseBodyDataData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListBizConditionResponseBodyDataData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListBizConditionResponseBodyDataData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public ListBizConditionResponseBodyDataData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public ListBizConditionResponseBodyDataData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListBizConditionResponseBodyDataData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public ListBizConditionResponseBodyDataData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public ListBizConditionResponseBodyDataData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class ListBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The business condition records on the current page. The Id of each item can be used to query details. The last page may contain fewer records than the PageSize.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListBizConditionResponseBodyDataData> data;

        /**
         * <p>The total number of records that meet the conditions. If DoNotCount is set to true, do not rely on this value to determine the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListBizConditionResponseBodyData self = new ListBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListBizConditionResponseBodyData setData(java.util.List<ListBizConditionResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListBizConditionResponseBodyDataData> getData() {
            return this.data;
        }

        public ListBizConditionResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
