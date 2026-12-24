// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetAtomicIndexVersionResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The snapshot and version information of the atomic metric for the specified version. For the version number, see VersionDTO.Version.</p>
     */
    @NameInMap("Data")
    public GetAtomicIndexVersionResponseBodyData data;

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

    public static GetAtomicIndexVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAtomicIndexVersionResponseBody self = new GetAtomicIndexVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAtomicIndexVersionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAtomicIndexVersionResponseBody setData(GetAtomicIndexVersionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAtomicIndexVersionResponseBodyData getData() {
        return this.data;
    }

    public GetAtomicIndexVersionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetAtomicIndexVersionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAtomicIndexVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAtomicIndexVersionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics extends TeaModel {
        /**
         * <p>The ID of the associated atomic metric. You can pass this value to the Id parameter of GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomIndexId")
        public Long atomIndexId;

        /**
         * <p>The aggregation or derived calculation method. If multiple calculation logics exist, view them by item in AtomicIndexLogics.</p>
         * 
         * <strong>example:</strong>
         * <p>COUNT(fct_c21c3ac0af.rpc_amount)</p>
         */
        @NameInMap("AtomIndexLogic")
        public String atomIndexLogic;

        /**
         * <p>The referenced metric represented by the business unit and atomic metric name. This can be used to distinguish references with the same name across business units.</p>
         * 
         * <strong>example:</strong>
         * <p>LD_odps_vvp_dev.c21c3ac0aa / 10</p>
         */
        @NameInMap("AtomIndexLogicByBizUnitAndName")
        public String atomIndexLogicByBizUnitAndName;

        /**
         * <p>The referenced atomic metric displayed by name to help understand the derived calculation method.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa / 10</p>
         */
        @NameInMap("AtomIndexLogicByName")
        public String atomIndexLogicByName;

        /**
         * <p>The time column configured for the associated business activity. This may differ from the time column specified for the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_time</p>
         */
        @NameInMap("BizProcessTimeColumnName")
        public String bizProcessTimeColumnName;

        /**
         * <p>The ID used to distinguish multiple calculation logics for the same object. This cannot be used as the ID of the object itself.</p>
         * 
         * <strong>example:</strong>
         * <p>223530</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the calculation method supports accumulation. A value of true indicates that accumulation is supported. A value of false indicates that the calculation results cannot be directly accumulated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The list of atomic metric IDs directly referenced by the calculation logic. You can query each item by using GetAtomicIndex.</p>
         */
        @NameInMap("LogicSourceIds")
        public java.util.List<Long> logicSourceIds;

        /**
         * <p>The ID of the source logical table. Select GetDimTable or GetFactTable based on ModelType and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The name of the source table used by the current calculation logic. For cross-project scenarios, use this in combination with ModelProjectId for positioning.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The project ID used to query the table referenced by this logic. This may differ from the project to which the metric or qualifier belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ModelProjectId")
        public Long modelProjectId;

        /**
         * <p>The type of the source logical table. Valid values:</p>
         * <ul>
         * <li>DIM: Dimension table.</li>
         * <li>DWD: Fact table.
         * This is used to select the source details API operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The list of parent atomic metric IDs referenced by this logic. You can call GetAtomicIndex for each item to view the upstream calculation method.</p>
         */
        @NameInMap("ParentAtomicIndexIds")
        public java.util.List<Long> parentAtomicIndexIds;

        /**
         * <p>The type of the calculation period. Valid values:</p>
         * <ul>
         * <li>1: Day.</li>
         * <li>2: Hour.</li>
         * <li>3: Minute.
         * Select the corresponding calculation logic based on the period.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>The source path and attribute name referenced by the logic. This parameter can be empty if no path is involved.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The identifier of the time field for the current logic, which corresponds to the attribute ID of the source table.</p>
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
         * <p>The format used to interpret the values of the time field for this logic.</p>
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

        public static GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics self = new GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setAtomIndexLogicByBizUnitAndName(String atomIndexLogicByBizUnitAndName) {
            this.atomIndexLogicByBizUnitAndName = atomIndexLogicByBizUnitAndName;
            return this;
        }
        public String getAtomIndexLogicByBizUnitAndName() {
            return this.atomIndexLogicByBizUnitAndName;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setAtomIndexLogicByName(String atomIndexLogicByName) {
            this.atomIndexLogicByName = atomIndexLogicByName;
            return this;
        }
        public String getAtomIndexLogicByName() {
            return this.atomIndexLogicByName;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setBizProcessTimeColumnName(String bizProcessTimeColumnName) {
            this.bizProcessTimeColumnName = bizProcessTimeColumnName;
            return this;
        }
        public String getBizProcessTimeColumnName() {
            return this.bizProcessTimeColumnName;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setLogicSourceIds(java.util.List<Long> logicSourceIds) {
            this.logicSourceIds = logicSourceIds;
            return this;
        }
        public java.util.List<Long> getLogicSourceIds() {
            return this.logicSourceIds;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setModelProjectId(Long modelProjectId) {
            this.modelProjectId = modelProjectId;
            return this;
        }
        public Long getModelProjectId() {
            return this.modelProjectId;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setParentAtomicIndexIds(java.util.List<Long> parentAtomicIndexIds) {
            this.parentAtomicIndexIds = parentAtomicIndexIds;
            return this;
        }
        public java.util.List<Long> getParentAtomicIndexIds() {
            return this.parentAtomicIndexIds;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setTimeColumn(Long timeColumn) {
            this.timeColumn = timeColumn;
            return this;
        }
        public Long getTimeColumn() {
            return this.timeColumn;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setTimeColumnName(String timeColumnName) {
            this.timeColumnName = timeColumnName;
            return this;
        }
        public String getTimeColumnName() {
            return this.timeColumnName;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

    }

    public static class GetAtomicIndexVersionResponseBodyDataBizEntity extends TeaModel {
        /**
         * <p>The flow instance identity associated upon entering the approval process. This parameter can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>The approval status. This parameter is returned when an approval record exists. Valid values:</p>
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
         * <p>The identifier of the user responsible for the business definition.</p>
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
         * <p>The identifier of the business unit to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business entity displayed in the console. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The identifier of the data domain to which the entity belongs. This is used separately from the business unit ID.</p>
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
         * <p>The identifier of the user who last modified this record.</p>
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
         * <p>The English name that identifies the business entity. To display the Chinese name, use Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>SUBMITTED: submitted</li>
         * <li>APPROVING: under approval</li>
         * <li>PUBLISHED: published</li>
         * <li>REJECT: rejected</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

        /**
         * <p>The identifier of the user responsible for daily O&amp;M.</p>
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
         * <li>0: draft</li>
         * <li>1: submitting</li>
         * <li>2: submitted</li>
         * <li>100: developing</li>
         * <li>200: publishing</li>
         * <li>201: published
         * For the online status, refer to OnlineStatus.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>For business objects, valid values include NORMAL (normal), ENUM (enumeration), VIRTUAL (virtual), and HIERARCHY (hierarchy). For business activities, valid values include BIZ_EVENT (event), BIZ_SNAPSHOT (snapshot), and BIZ_PROCESS (process).</p>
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
         * <p>Valid values:</p>
         * <ul>
         * <li>BIZ_OBJECT: business object</li>
         * <li>BIZ_PROCESS: business activity
         * For specific subtypes, refer to SubdividedType.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAtomicIndexVersionResponseBodyDataBizEntity build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexVersionResponseBodyDataBizEntity self = new GetAtomicIndexVersionResponseBodyDataBizEntity();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetAtomicIndexVersionResponseBodyDataBizEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetAtomicIndexVersionResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. This can be used to identify the data domain part in naming.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The identifier of the user responsible for the business definition.</p>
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
         * <p>The identifier of the business unit to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name used to display the data domain in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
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
         * <p>交易/支付</p>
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
         * <p>The display name of the user who last modified this record. Use LastModifier to identify the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name of the data domain. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The identifier of the user responsible for daily O&amp;M.</p>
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
         * <p>The direct parent data domain used to build the data domain hierarchy. Top-level data domains may not have a parent.</p>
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

        public static GetAtomicIndexVersionResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexVersionResponseBodyDataDataDomain self = new GetAtomicIndexVersionResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetAtomicIndexVersionResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetAtomicIndexVersionResponseBodyDataVersionDTO extends TeaModel {
        /**
         * <p>The change description provided when this version was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement payment definition</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Indicates whether this version has a publish record. You must still specify the version number to view the version content.</p>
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
         * <p>The identifier of this version record. Use ModelId and Version when you query version details.</p>
         * 
         * <strong>example:</strong>
         * <p>902</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The identifier of the modeling object corresponding to the current version. Pass this value as Id when you query the details of this version.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The value is ATOM_INDEX, which indicates that this version belongs to an atomic metric.</p>
         * 
         * <strong>example:</strong>
         * <p>ATOM_INDEX</p>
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
         * <p>The identifier of the user who generated this version.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("UserId")
        public String userId;

        /**
         * <p>The display name of the user who generated this version.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("UserName")
        public String userName;

        /**
         * <p>After you select this version, pass the field value as a string to the ModelVersion parameter of the corresponding version details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetAtomicIndexVersionResponseBodyDataVersionDTO build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexVersionResponseBodyDataVersionDTO self = new GetAtomicIndexVersionResponseBodyDataVersionDTO();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setExistPublished(Boolean existPublished) {
            this.existPublished = existPublished;
            return this;
        }
        public Boolean getExistPublished() {
            return this.existPublished;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setOneDataType(String oneDataType) {
            this.oneDataType = oneDataType;
            return this;
        }
        public String getOneDataType() {
            return this.oneDataType;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public GetAtomicIndexVersionResponseBodyDataVersionDTO setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetAtomicIndexVersionResponseBodyData extends TeaModel {
        /**
         * <p>The flow instance identity associated upon entering the approval process. This parameter can be empty if no approval is initiated.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public Long approvalProcessId;

        /**
         * <p>The approval status. This parameter is returned when an approval record exists. Valid values:</p>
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
         * <p>The aggregation or derived calculation method. If multiple calculation logics exist, view them by item in AtomicIndexLogics.</p>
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
         * <p>The calculation logic of the atomic metric for each period. Select the corresponding item based on PeriodType. For common metrics, view the source table. For derived atomic metrics, view the referenced parent metrics.</p>
         */
        @NameInMap("AtomicIndexLogics")
        public java.util.List<GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics> atomicIndexLogics;

        /**
         * <p>The information about the associated business entity. Type distinguishes between business objects and business activities, and SubdividedType provides the subdivided type.</p>
         */
        @NameInMap("BizEntity")
        public GetAtomicIndexVersionResponseBodyDataBizEntity bizEntity;

        /**
         * <p>The identifier of the associated business object or business activity. For entity categories, refer to BizEntity.Type.</p>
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
         * <p>The identifier of the user responsible for the business definition.</p>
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
         * <p>The Chinese name used to display the business unit. Use BizUnitId for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The identifier of the business unit to which the entity belongs. This can be used to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The English name that identifies the business unit to which the object belongs. This may differ from the project name.</p>
         * 
         * <strong>example:</strong>
         * <p>trade</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>The Chinese name used to display the atomic metric in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付笔数</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The information about the data domain to which the entity belongs, including the current level identifier, name, and parent data domain identifier. This can be used to locate business ownership.</p>
         */
        @NameInMap("DataDomain")
        public GetAtomicIndexVersionResponseBodyDataDataDomain dataDomain;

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
         * <p>The data type of the calculation result, such as BIGINT, DOUBLE, or STRING. The specific data type is determined by the metric definition and the computing engine.</p>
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
         * <p>Description of the number of payments</p>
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
         * <p>Specifies whether the calculation method supports accumulation. A value of true indicates that accumulation is supported. A value of false indicates that the calculation results cannot be directly accumulated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>The identifier of the user who last modified this record.</p>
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
         * <p>Specifies whether compute logic is configured. If the value is true, view the itemized logic by period. If the value is false, queries from the same source may not have available groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>The ID of the source logical table. Select GetDimTable or GetFactTable based on ModelType and pass this value as ModelId. Composite logic may not have a single source.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The type of the source logical table. Valid values:</p>
         * <ul>
         * <li>DIM: Dimension table.</li>
         * <li>DWD: Fact table.
         * This is used to select the source details API operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DWD</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The English name of the atomic metric. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The identifier of the user responsible for daily O&amp;M.</p>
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
         * <p>The list of parent atomic metric IDs associated with the derived atomic metric. This field can be empty for common metrics. For period-based dependencies, refer to AtomicIndexLogics.</p>
         */
        @NameInMap("ParentIds")
        public java.util.List<Long> parentIds;

        /**
         * <p>The list of available calculation period types for the metric, such as 1 day, 2 hours, or 3 minutes. The specific logic is distinguished by the PeriodType in AtomicIndexLogics.</p>
         */
        @NameInMap("PeriodTypes")
        public java.util.List<Integer> periodTypes;

        /**
         * <p>The display name of the project to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>交易开发项目</p>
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
         * <p>The name of the project to which the object belongs. Use the corresponding project ID when you call the details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The project to which the source logical table belongs. Use this parameter together with ModelId when you query the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("SourceModelProjectId")
        public Long sourceModelProjectId;

        /**
         * <p>The source path and attribute name referenced by the logic. This parameter can be empty if no path is involved.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an.c21c3ac0aon_id</p>
         */
        @NameInMap("SourcePathAttribute")
        public String sourcePathAttribute;

        /**
         * <p>The development status. Valid values: 0 (draft), 1 (submitting), 2 (submitted), and 100 (developing). Objects submitted in the development environment must be separately published to the production environment.</p>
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
         * <p>The ID of the attribute used as the business time in the source logical table. This corresponds to the Id field in AttributeList.</p>
         * 
         * <strong>example:</strong>
         * <p>302</p>
         */
        @NameInMap("TimeColAttributeId")
        public Long timeColAttributeId;

        /**
         * <p>The date and time format used when the business time field is read.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("TimeColFormat")
        public String timeColFormat;

        /**
         * <p>The identifier of the unit of measurement configured for the metric. This field may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>8010</p>
         */
        @NameInMap("UnitId")
        public Long unitId;

        /**
         * <p>The display unit used for result values. This field may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("UnitName")
        public String unitName;

        /**
         * <p>The current modeling creation process uses 0 by default. For specific units, refer to UnitId and UnitName.</p>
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

        /**
         * <p>The version record selected for this query. Version is the submitted version number, and ModelId is the ID of the modeling object.</p>
         */
        @NameInMap("VersionDTO")
        public GetAtomicIndexVersionResponseBodyDataVersionDTO versionDTO;

        public static GetAtomicIndexVersionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAtomicIndexVersionResponseBodyData self = new GetAtomicIndexVersionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAtomicIndexVersionResponseBodyData setApprovalProcessId(Long approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public Long getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetAtomicIndexVersionResponseBodyData setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetAtomicIndexVersionResponseBodyData setAtomIndexLogic(String atomIndexLogic) {
            this.atomIndexLogic = atomIndexLogic;
            return this;
        }
        public String getAtomIndexLogic() {
            return this.atomIndexLogic;
        }

        public GetAtomicIndexVersionResponseBodyData setAtomIndexType(String atomIndexType) {
            this.atomIndexType = atomIndexType;
            return this;
        }
        public String getAtomIndexType() {
            return this.atomIndexType;
        }

        public GetAtomicIndexVersionResponseBodyData setAtomicIndexLogics(java.util.List<GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics> atomicIndexLogics) {
            this.atomicIndexLogics = atomicIndexLogics;
            return this;
        }
        public java.util.List<GetAtomicIndexVersionResponseBodyDataAtomicIndexLogics> getAtomicIndexLogics() {
            return this.atomicIndexLogics;
        }

        public GetAtomicIndexVersionResponseBodyData setBizEntity(GetAtomicIndexVersionResponseBodyDataBizEntity bizEntity) {
            this.bizEntity = bizEntity;
            return this;
        }
        public GetAtomicIndexVersionResponseBodyDataBizEntity getBizEntity() {
            return this.bizEntity;
        }

        public GetAtomicIndexVersionResponseBodyData setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public GetAtomicIndexVersionResponseBodyData setBizEntityType(Long bizEntityType) {
            this.bizEntityType = bizEntityType;
            return this;
        }
        public Long getBizEntityType() {
            return this.bizEntityType;
        }

        public GetAtomicIndexVersionResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetAtomicIndexVersionResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyData setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetAtomicIndexVersionResponseBodyData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetAtomicIndexVersionResponseBodyData setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public GetAtomicIndexVersionResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetAtomicIndexVersionResponseBodyData setDataDomain(GetAtomicIndexVersionResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetAtomicIndexVersionResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetAtomicIndexVersionResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetAtomicIndexVersionResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetAtomicIndexVersionResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetAtomicIndexVersionResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetAtomicIndexVersionResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetAtomicIndexVersionResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAtomicIndexVersionResponseBodyData setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public GetAtomicIndexVersionResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetAtomicIndexVersionResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetAtomicIndexVersionResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetAtomicIndexVersionResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetAtomicIndexVersionResponseBodyData setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public GetAtomicIndexVersionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAtomicIndexVersionResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetAtomicIndexVersionResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetAtomicIndexVersionResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAtomicIndexVersionResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetAtomicIndexVersionResponseBodyData setParentIds(java.util.List<Long> parentIds) {
            this.parentIds = parentIds;
            return this;
        }
        public java.util.List<Long> getParentIds() {
            return this.parentIds;
        }

        public GetAtomicIndexVersionResponseBodyData setPeriodTypes(java.util.List<Integer> periodTypes) {
            this.periodTypes = periodTypes;
            return this;
        }
        public java.util.List<Integer> getPeriodTypes() {
            return this.periodTypes;
        }

        public GetAtomicIndexVersionResponseBodyData setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetAtomicIndexVersionResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetAtomicIndexVersionResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetAtomicIndexVersionResponseBodyData setSourceModelProjectId(Long sourceModelProjectId) {
            this.sourceModelProjectId = sourceModelProjectId;
            return this;
        }
        public Long getSourceModelProjectId() {
            return this.sourceModelProjectId;
        }

        public GetAtomicIndexVersionResponseBodyData setSourcePathAttribute(String sourcePathAttribute) {
            this.sourcePathAttribute = sourcePathAttribute;
            return this;
        }
        public String getSourcePathAttribute() {
            return this.sourcePathAttribute;
        }

        public GetAtomicIndexVersionResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetAtomicIndexVersionResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetAtomicIndexVersionResponseBodyData setTimeColAttributeId(Long timeColAttributeId) {
            this.timeColAttributeId = timeColAttributeId;
            return this;
        }
        public Long getTimeColAttributeId() {
            return this.timeColAttributeId;
        }

        public GetAtomicIndexVersionResponseBodyData setTimeColFormat(String timeColFormat) {
            this.timeColFormat = timeColFormat;
            return this;
        }
        public String getTimeColFormat() {
            return this.timeColFormat;
        }

        public GetAtomicIndexVersionResponseBodyData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public GetAtomicIndexVersionResponseBodyData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public GetAtomicIndexVersionResponseBodyData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

        public GetAtomicIndexVersionResponseBodyData setUsedAttributes(java.util.List<String> usedAttributes) {
            this.usedAttributes = usedAttributes;
            return this;
        }
        public java.util.List<String> getUsedAttributes() {
            return this.usedAttributes;
        }

        public GetAtomicIndexVersionResponseBodyData setUsedFields(java.util.List<String> usedFields) {
            this.usedFields = usedFields;
            return this;
        }
        public java.util.List<String> getUsedFields() {
            return this.usedFields;
        }

        public GetAtomicIndexVersionResponseBodyData setVersionDTO(GetAtomicIndexVersionResponseBodyDataVersionDTO versionDTO) {
            this.versionDTO = versionDTO;
            return this;
        }
        public GetAtomicIndexVersionResponseBodyDataVersionDTO getVersionDTO() {
            return this.versionDTO;
        }

    }

}
