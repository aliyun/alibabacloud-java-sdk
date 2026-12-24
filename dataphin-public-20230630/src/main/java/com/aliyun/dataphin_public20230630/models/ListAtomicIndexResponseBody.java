// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results of atomic metrics. The record list is in Data.Data, and the total count is in Data.TotalCount.</p>
     */
    @NameInMap("Data")
    public ListAtomicIndexResponseBodyData data;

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

    public static ListAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAtomicIndexResponseBody self = new ListAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAtomicIndexResponseBody setData(ListAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public ListAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListAtomicIndexResponseBodyDataDataAtomicIndexLogics extends TeaModel {
        /**
         * <p>The ID of the associated atomic metric. You can pass this value to the Id parameter of GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomIndexId")
        public Long atomIndexId;

        /**
         * <p>Describes the aggregation or derivation calculation method. If multiple calculation logics exist, refer to the items in AtomicIndexLogics.</p>
         * 
         * <strong>example:</strong>
         * <p>COUNT(fct_c21c3ac0af.rpc_amount)</p>
         */
        @NameInMap("AtomIndexLogic")
        public String atomIndexLogic;

        /**
         * <p>Represents the referenced metric by using the business unit and atomic metric names. This can be used to distinguish references with the same name across different business units.</p>
         * 
         * <strong>example:</strong>
         * <p>LD_odps_vvp_dev.c21c3ac0aa / 10</p>
         */
        @NameInMap("AtomIndexLogicByBizUnitAndName")
        public String atomIndexLogicByBizUnitAndName;

        /**
         * <p>Displays the referenced atomic metrics by name to facilitate the understanding of the derivation calculation logic.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa / 10</p>
         */
        @NameInMap("AtomIndexLogicByName")
        public String atomIndexLogicByName;

        /**
         * <p>The time column configured for the associated business process. This may differ from the time column specified for the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_time</p>
         */
        @NameInMap("BizProcessTimeColumnName")
        public String bizProcessTimeColumnName;

        /**
         * <p>Distinguishes multiple calculation logics for the same object. This cannot be used as the ID of the object itself.</p>
         * 
         * <strong>example:</strong>
         * <p>223530</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether this calculation logic supports accumulation. A value of true indicates that accumulation is supported. A value of false indicates that the calculation results cannot be directly accumulated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The list of atomic metric IDs directly referenced by the calculation logic. You can use GetAtomicIndex to query each item.</p>
         */
        @NameInMap("LogicSourceIds")
        public java.util.List<Long> logicSourceIds;

        /**
         * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logics may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The name of the source table used by the current calculation logic. When crossing projects, use this in combination with ModelProjectId for positioning.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The project ID used when querying the table referenced by this logic. This may differ from the project to which the metric or restriction belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ModelProjectId")
        public Long modelProjectId;

        /**
         * <p>The type of the source logical table. Used to select the source details API operation. Valid values:</p>
         * <ul>
         * <li>DIM: Dimension table.</li>
         * <li>DWD: Fact table.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The list of parent atomic metric IDs referenced by this logic. You can call GetAtomicIndex for each item to view the upstream calculation logic.</p>
         */
        @NameInMap("ParentAtomicIndexIds")
        public java.util.List<Long> parentAtomicIndexIds;

        /**
         * <p>The calculation period type. Select the corresponding calculation logic based on the period. Valid values:</p>
         * <ul>
         * <li>1: Day.</li>
         * <li>2: Hour.</li>
         * <li>3: Minute.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>Identifies the source path and attribute name referenced by the logic. This can be empty if no path is involved.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The time field identifier for the current logic, which corresponds to the attribute ID of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>302</p>
         */
        @NameInMap("TimeColumn")
        public Long timeColumn;

        /**
         * <p>The English name of the source field used by the current logic to divide the statistical time.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_time</p>
         */
        @NameInMap("TimeColumnName")
        public String timeColumnName;

        /**
         * <p>The format used when interpreting the values of the time field for this logic.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("TimeFormat")
        public String timeFormat;

        /**
         * <p>The list of attributes referenced by the calculation expression. This is used to verify the logical attribute dependencies.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of field names referenced by the calculation expression. The field names may include the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static ListAtomicIndexResponseBodyDataDataAtomicIndexLogics build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexResponseBodyDataDataAtomicIndexLogics self = new ListAtomicIndexResponseBodyDataDataAtomicIndexLogics();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setAtomIndexLogicByBizUnitAndName(String atomIndexLogicByBizUnitAndName) {
            this.atomIndexLogicByBizUnitAndName = atomIndexLogicByBizUnitAndName;
            return this;
        }
        public String getAtomIndexLogicByBizUnitAndName() {
            return this.atomIndexLogicByBizUnitAndName;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setAtomIndexLogicByName(String atomIndexLogicByName) {
            this.atomIndexLogicByName = atomIndexLogicByName;
            return this;
        }
        public String getAtomIndexLogicByName() {
            return this.atomIndexLogicByName;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setBizProcessTimeColumnName(String bizProcessTimeColumnName) {
            this.bizProcessTimeColumnName = bizProcessTimeColumnName;
            return this;
        }
        public String getBizProcessTimeColumnName() {
            return this.bizProcessTimeColumnName;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setParentAtomicIndexIds(java.util.List<Long> parentAtomicIndexIds) {
            this.parentAtomicIndexIds = parentAtomicIndexIds;
            return this;
        }
        public java.util.List<Long> getParentAtomicIndexIds() {
            return this.parentAtomicIndexIds;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setTimeColumn(Long timeColumn) {
            this.timeColumn = timeColumn;
            return this;
        }
        public Long getTimeColumn() {
            return this.timeColumn;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setTimeColumnName(String timeColumnName) {
            this.timeColumnName = timeColumnName;
            return this;
        }
        public String getTimeColumnName() {
            return this.timeColumnName;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public ListAtomicIndexResponseBodyDataDataAtomicIndexLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class ListAtomicIndexResponseBodyDataDataBizEntity extends TeaModel {
        /**
         * <p>The flow instance identity associated after entering the approval flow. This parameter can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>Returned when an approval record exists. Valid values:</p>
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
         * <p>The user ID of the business owner responsible for the business logic.</p>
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
         * <p>The ID of the business unit to which the entity belongs. This can be used to restrict the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business entity displayed in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the data domain to which the entity belongs. This field is used separately from the business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The user ID of the data owner responsible for data management.</p>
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
         * <p>The business meaning or usage instructions of the business entity. This field can be empty if not specified.</p>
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
         * <p>The ID of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the user who last modified this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name of the business entity. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>SUBMITTED: Submitted.</li>
         * <li>APPROVING: Under approval.</li>
         * <li>PUBLISHED: Published.</li>
         * <li>REJECT: Rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

        /**
         * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: Developing.</li>
         * <li>200: Publishing.</li>
         * <li>201: Published.
         * For the online status, refer to OnlineStatus.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>Valid values for business objects:</p>
         * <ul>
         * <li>NORMAL: Normal.</li>
         * <li>ENUM: Enumeration.</li>
         * <li>VIRTUAL: Virtual.</li>
         * <li>HIERARCHY: Hierarchy.
         * Valid values for business activities:</li>
         * <li>BIZ_EVENT: Event.</li>
         * <li>BIZ_SNAPSHOT: Snapshot.</li>
         * <li>BIZ_PROCESS: Process.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>BIZ_OBJECT: Business object.</li>
         * <li>BIZ_PROCESS: Business activity.
         * For specific subtypes, refer to SubdividedType.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAtomicIndexResponseBodyDataDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexResponseBodyDataDataBizEntity self = new ListAtomicIndexResponseBodyDataDataBizEntity();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public ListAtomicIndexResponseBodyDataDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAtomicIndexResponseBodyDataDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. This can be used to identify the data domain part in naming.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user ID of the business owner responsible for the business logic.</p>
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
         * <p>The ID of the business unit to which the entity belongs. This can be used to restrict the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the data domain used for UI display. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner responsible for data management.</p>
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
         * <p>The ID of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the user who last modified this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name that identifies the data domain. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The ID of the direct parent used to build the data domain hierarchy. Top-level domains may not have a parent.</p>
         * 
         * <strong>example:</strong>
         * <p>102</p>
         */
        @NameInMap("ParentDataDomainId")
        public Long parentDataDomainId;

        /**
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static ListAtomicIndexResponseBodyDataDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexResponseBodyDataDataDataDomain self = new ListAtomicIndexResponseBodyDataDataDataDomain();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public ListAtomicIndexResponseBodyDataDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListAtomicIndexResponseBodyDataData extends TeaModel {
        /**
         * <p>The flow instance identity associated after entering the approval flow. This parameter can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public Long approvalProcessId;

        /**
         * <p>Returned when an approval record exists. Valid values:</p>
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
         * <p>Describes the aggregation or derivation calculation method. If multiple calculation logics exist, refer to the items in AtomicIndexLogics.</p>
         * 
         * <strong>example:</strong>
         * <p>COUNT(fct_c21c3ac0af.rpc_amount)</p>
         */
        @NameInMap("AtomIndexLogic")
        public String atomIndexLogic;

        /**
         * <p>The type of the atomic metric. Valid values:</p>
         * <ul>
         * <li>PROTO: Common atomic metric.</li>
         * <li>DERIVED: Derived atomic metric.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROTO</p>
         */
        @NameInMap("AtomIndexType")
        public String atomIndexType;

        /**
         * <p>The calculation logics of the atomic metric for each period. Select the corresponding item based on PeriodType. For common metrics, view the source table. For derived atomic metrics, view the referenced parent metrics.</p>
         */
        @NameInMap("AtomicIndexLogics")
        public java.util.List<ListAtomicIndexResponseBodyDataDataAtomicIndexLogics> atomicIndexLogics;

        /**
         * <p>The information about the associated business entity. Type distinguishes between business objects and business processes, and SubdividedType provides the subdivided type.</p>
         */
        @NameInMap("BizEntity")
        public ListAtomicIndexResponseBodyDataDataBizEntity bizEntity;

        /**
         * <p>The identifier of the associated business object or business activity. For entity categories, refer to BizEntity.Type.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>The user ID of the business owner responsible for the business logic.</p>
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
         * <p>The Chinese name of the business unit used for display purposes. Use BizUnitId for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The ID of the business unit to which the entity belongs. This can be used to restrict the list query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The English name of the business unit to which the object belongs. This may differ from the project name.</p>
         * 
         * <strong>example:</strong>
         * <p>trade</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>The Chinese name of the atomic metric used for UI display. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Number of payments</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The information about the data domain to which the entity belongs, including the ID and name of the current level and the ID of the parent data domain. This can be used to determine business ownership.</p>
         */
        @NameInMap("DataDomain")
        public ListAtomicIndexResponseBodyDataDataDataDomain dataDomain;

        /**
         * <p>The user ID of the data owner responsible for data management.</p>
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
         * <p>The data type of the calculation result, such as BIGINT, DOUBLE, or STRING. The specific type is determined by the metric definition and the computing engine.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The business meaning or usage instructions of the atomic metric. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of payment count</p>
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
         * <p>The object ID used to query the details of the atomic metric. Pass this value to the Id parameter of GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether this calculation logic supports accumulation. A value of true indicates that accumulation is supported. A value of false indicates that the calculation results cannot be directly accumulated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The ID of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The display name of the user who last modified this record. Use LastModifier to identify the user.</p>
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
         * <p>Select GetDimTable or GetFactTable based on ModelType, and pass this value as ModelId. Composite logics may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The type of the source logical table. Used to select the source details API operation. Valid values:</p>
         * <ul>
         * <li>DIM: Dimension table.</li>
         * <li>DWD: Fact table.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The English name that identifies the atomic metric. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OpsOwnerName")
        public String opsOwnerName;

        /**
         * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The list of parent atomic metric IDs associated with a derived atomic metric. This field can be empty for regular metrics. For period-based dependencies, refer to AtomicIndexLogics.</p>
         */
        @NameInMap("ParentIds")
        public java.util.List<Long> parentIds;

        /**
         * <p>The list of available calculation period types for the metric, such as 1 day, 2 hours, or 3 minutes. The specific logic is distinguished by PeriodType in AtomicIndexLogics.</p>
         */
        @NameInMap("PeriodTypes")
        public java.util.List<Integer> periodTypes;

        /**
         * <p>The display name of the project to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction development project</p>
         */
        @NameInMap("ProjectCn")
        public String projectCn;

        /**
         * <p>The identifier of the project to which the object belongs. Pass this value together with Env when querying the object.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The name of the project to which the object belongs. Use the corresponding project ID when calling the details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The project to which the source logical table belongs. It is used together with ModelId when querying source tables.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("SourceModelProjectId")
        public Long sourceModelProjectId;

        /**
         * <p>Identifies the source path and attribute name referenced by the logic. This can be empty if no path is involved.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The development status. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: In development. After a task is submitted in the development environment, it must be separately published to the production environment.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The ID of the attribute used as the business time in the source logical table. It corresponds to Id in AttributeList.</p>
         * 
         * <strong>example:</strong>
         * <p>302</p>
         */
        @NameInMap("TimeColAttributeId")
        public Long timeColAttributeId;

        /**
         * <p>The date and time format used when reading the business time field.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("TimeColFormat")
        public String timeColFormat;

        /**
         * <p>The identifier of the measurement unit configured for the metric. It may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>8010</p>
         */
        @NameInMap("UnitId")
        public Long unitId;

        /**
         * <p>The display unit used for result values. It may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>Yuan</p>
         */
        @NameInMap("UnitName")
        public String unitName;

        /**
         * <p>The default value in the current modeling creation process is 0. For the specific unit, refer to UnitId and UnitName.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnitType")
        public Long unitType;

        /**
         * <p>The list of attributes referenced by the calculation expression. This is used to verify the logical attribute dependencies.</p>
         */
        @NameInMap("UsedAttributes")
        public java.util.List<String> usedAttributes;

        /**
         * <p>The list of field names referenced by the calculation expression. The field names may include the source table prefix, such as fct_c21c3ac0af.rpc_amount.</p>
         */
        @NameInMap("UsedFields")
        public java.util.List<String> usedFields;

        public static ListAtomicIndexResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexResponseBodyDataData self = new ListAtomicIndexResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexResponseBodyDataData setApprovalProcessId(Long approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public Long getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public ListAtomicIndexResponseBodyDataData setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public ListAtomicIndexResponseBodyDataData setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public ListAtomicIndexResponseBodyDataData setAtomIndexType(String atomIndexType) {
            this.atomIndexType = atomIndexType;
            return this;
        }
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        public ListAtomicIndexResponseBodyDataData setAtomicIndexLogics(java.util.List<ListAtomicIndexResponseBodyDataDataAtomicIndexLogics> atomicIndexLogics) {
            this.atomicIndexLogics = atomicIndexLogics;
            return this;
        }
        public java.util.List<ListAtomicIndexResponseBodyDataDataAtomicIndexLogics> getAtomicIndexLogics() {
            return this.atomicIndexLogics;
        }

        public ListAtomicIndexResponseBodyDataData setBizEntity(ListAtomicIndexResponseBodyDataDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public ListAtomicIndexResponseBodyDataDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public ListAtomicIndexResponseBodyDataData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public ListAtomicIndexResponseBodyDataData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListAtomicIndexResponseBodyDataData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListAtomicIndexResponseBodyDataData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public ListAtomicIndexResponseBodyDataData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListAtomicIndexResponseBodyDataData setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public ListAtomicIndexResponseBodyDataData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListAtomicIndexResponseBodyDataData setDataDomain(ListAtomicIndexResponseBodyDataDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public ListAtomicIndexResponseBodyDataDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public ListAtomicIndexResponseBodyDataData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListAtomicIndexResponseBodyDataData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListAtomicIndexResponseBodyDataData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public ListAtomicIndexResponseBodyDataData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListAtomicIndexResponseBodyDataData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListAtomicIndexResponseBodyDataData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListAtomicIndexResponseBodyDataData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAtomicIndexResponseBodyDataData setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public ListAtomicIndexResponseBodyDataData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListAtomicIndexResponseBodyDataData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListAtomicIndexResponseBodyDataData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public ListAtomicIndexResponseBodyDataData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public ListAtomicIndexResponseBodyDataData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public ListAtomicIndexResponseBodyDataData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAtomicIndexResponseBodyDataData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListAtomicIndexResponseBodyDataData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListAtomicIndexResponseBodyDataData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListAtomicIndexResponseBodyDataData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListAtomicIndexResponseBodyDataData setParentIds(java.util.List<Long> parentIds) {
            this.parentIds = parentIds;
            return this;
        }
        public java.util.List<Long> getParentIds() {
            return this.parentIds;
        }

        public ListAtomicIndexResponseBodyDataData setPeriodTypes(java.util.List<Integer> periodTypes) {
            this.periodTypes = periodTypes;
            return this;
        }
        public java.util.List<Integer> getPeriodTypes() {
            return this.periodTypes;
        }

        public ListAtomicIndexResponseBodyDataData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public ListAtomicIndexResponseBodyDataData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListAtomicIndexResponseBodyDataData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListAtomicIndexResponseBodyDataData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public ListAtomicIndexResponseBodyDataData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public ListAtomicIndexResponseBodyDataData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListAtomicIndexResponseBodyDataData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public ListAtomicIndexResponseBodyDataData setTimeColAttributeId(Long timeColAttributeId) {
            this.timeColAttributeId = timeColAttributeId;
            return this;
        }
        public Long getTimeColAttributeId() {
            return this.timeColAttributeId;
        }

        public ListAtomicIndexResponseBodyDataData setTimeColFormat(String timeColFormat) {
            this.timeColFormat = timeColFormat;
            return this;
        }
        public String getTimeColFormat() {
            return this.timeColFormat;
        }

        public ListAtomicIndexResponseBodyDataData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public ListAtomicIndexResponseBodyDataData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public ListAtomicIndexResponseBodyDataData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

        public ListAtomicIndexResponseBodyDataData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public ListAtomicIndexResponseBodyDataData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class ListAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The atomic metric records on the current page. The Id of each item can be used to query details. The last page may contain fewer records than the PageSize value.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListAtomicIndexResponseBodyDataData> data;

        /**
         * <p>The total number of records that meet the conditions. If DoNotCount is set to true, this value is not used to determine the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAtomicIndexResponseBodyData self = new ListAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAtomicIndexResponseBodyData setData(java.util.List<ListAtomicIndexResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListAtomicIndexResponseBodyDataData> getData() {
            return this.data;
        }

        public ListAtomicIndexResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
