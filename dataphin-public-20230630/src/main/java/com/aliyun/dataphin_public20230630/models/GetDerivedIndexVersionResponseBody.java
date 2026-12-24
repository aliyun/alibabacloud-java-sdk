// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexVersionResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The snapshot and version information of the derived metric for a specified version. For the version number, see VersionDTO.Version.</p>
     */
    @NameInMap("Data")
    public GetDerivedIndexVersionResponseBodyData data;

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

    public static GetDerivedIndexVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexVersionResponseBody self = new GetDerivedIndexVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexVersionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetDerivedIndexVersionResponseBody setData(GetDerivedIndexVersionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDerivedIndexVersionResponseBodyData getData() {
        return this.data;
    }

    public GetDerivedIndexVersionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetDerivedIndexVersionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetDerivedIndexVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDerivedIndexVersionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetDerivedIndexVersionResponseBodyDataCatalogDTOS extends TeaModel {
        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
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
         * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the metric catalog displayed in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付</p>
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
         * <p>The business meaning or usage instructions of the metric catalog. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment instructions</p>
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
         * <p>The unique identifier of the metric catalog within its scope.</p>
         * 
         * <strong>example:</strong>
         * <p>620</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user ID of the user who last modified this record.</p>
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
         * <p>The English name of the metric catalog. To display the Chinese name, read Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>payment</p>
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
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDerivedIndexVersionResponseBodyDataCatalogDTOS build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataCatalogDTOS self = new GetDerivedIndexVersionResponseBodyDataCatalogDTOS();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexVersionResponseBodyDataCatalogDTOS setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation configured for the data domain. You can use it to identify the data domain part in the naming.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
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
         * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the data domain displayed in the user interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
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
         * <p>The Chinese path containing the names of parent data domains.</p>
         * 
         * <strong>example:</strong>
         * <p>交易/支付</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The English path containing the names of parent data domains.</p>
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
         * <p>The user ID of the user who last modified this record.</p>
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
         * <p>The English name of the data domain. To display the Chinese name, read the Cn field.</p>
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
         * <p>The ID of the direct parent data domain used to build the data domain hierarchy. Top-level data domains may not have a parent.</p>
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

        public static GetDerivedIndexVersionResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataDataDomain self = new GetDerivedIndexVersionResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetDerivedIndexVersionResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>买家维度</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. Use this value as the ModelId parameter when calling GetDimTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>The name of the dimension to which the current statistical path points.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("DimName")
        public String dimName;

        /**
         * <p>The path from the source table to the destination dimension. When creating a metric, use the actual available paths returned by GetDerivedIndexOptions.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The role used to distinguish multiple references to the same dimension within the same granularity. This parameter is required when the same dimension is referenced multiple times. Leave it empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths self = new GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataParentAtomicIndex extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. Use this value to call GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business filter associated with the current logic. Pass this value to the Id parameter of GetBizCondition when querying business filters.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The statistical paths from the current parent metric to each dimension. Roles are required to distinguish references only when the same dimension appears multiple times in the granularity.</p>
         */
        @NameInMap("DimPaths")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths> dimPaths;

        public static GetDerivedIndexVersionResponseBodyDataParentAtomicIndex build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataParentAtomicIndex self = new GetDerivedIndexVersionResponseBodyDataParentAtomicIndex();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndex setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndex setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndex setDimPaths(java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>买家维度</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. Use this value as the ModelId parameter when calling GetDimTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>The name of the dimension to which the current statistical path points.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("DimName")
        public String dimName;

        /**
         * <p>The path from the source table to the destination dimension. When creating a metric, use the actual available paths returned by GetDerivedIndexOptions.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The role used to distinguish multiple references to the same dimension within the same granularity. This parameter is required when the same dimension is referenced multiple times. Leave it empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths self = new GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. Use this value to call GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business filter associated with the current logic. Pass this value to the Id parameter of GetBizCondition when querying business filters.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The statistical paths from the current parent metric to each dimension. Roles are required to distinguish references only when the same dimension appears multiple times in the granularity.</p>
         */
        @NameInMap("DimPaths")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths> dimPaths;

        public static GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes self = new GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes setDimPaths(java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexesDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataPartitions extends TeaModel {
        /**
         * <p>The identifier of the partition field in the corresponding materialized field or aggregate table attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>223398</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The display name that describes the meaning of the logical partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>业务日期</p>
         */
        @NameInMap("PartitionCn")
        public String partitionCn;

        /**
         * <p>The data type of the partition column in the corresponding physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("PartitionColumnDataType")
        public String partitionColumnDataType;

        /**
         * <p>The description of the partition column recorded in the physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>Statistical date</p>
         */
        @NameInMap("PartitionColumnDesc")
        public String partitionColumnDesc;

        /**
         * <p>The column name used when the logical partition is mapped to the physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>ds</p>
         */
        @NameInMap("PartitionColumnName")
        public String partitionColumnName;

        /**
         * <p>The data type of the logical partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("PartitionDataType")
        public String partitionDataType;

        /**
         * <p>The format used to generate or parse partition values, such as yyyyMMdd for daily partitions.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyyMMdd</p>
         */
        @NameInMap("PartitionFormat")
        public String partitionFormat;

        /**
         * <p>The name that identifies the partition in the logical model.</p>
         * 
         * <strong>example:</strong>
         * <p>ds</p>
         */
        @NameInMap("PartitionName")
        public String partitionName;

        /**
         * <p>Applies only to time partitions. Valid values: 1: Daily partition. 2: Hourly partition. 3: Minute partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionType")
        public Integer partitionType;

        /**
         * <p>This field may be returned for externally registered metrics. Indicates whether the mapped column exists in the corresponding physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PhysicalColumnExist")
        public Boolean physicalColumnExist;

        public static GetDerivedIndexVersionResponseBodyDataPartitions build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataPartitions self = new GetDerivedIndexVersionResponseBodyDataPartitions();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionCn(String partitionCn) {
            this.partitionCn = partitionCn;
            return this;
        }
        public String getPartitionCn() {
            return this.partitionCn;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionColumnDataType(String partitionColumnDataType) {
            this.partitionColumnDataType = partitionColumnDataType;
            return this;
        }
        public String getPartitionColumnDataType() {
            return this.partitionColumnDataType;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionColumnDesc(String partitionColumnDesc) {
            this.partitionColumnDesc = partitionColumnDesc;
            return this;
        }
        public String getPartitionColumnDesc() {
            return this.partitionColumnDesc;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionColumnName(String partitionColumnName) {
            this.partitionColumnName = partitionColumnName;
            return this;
        }
        public String getPartitionColumnName() {
            return this.partitionColumnName;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionDataType(String partitionDataType) {
            this.partitionDataType = partitionDataType;
            return this;
        }
        public String getPartitionDataType() {
            return this.partitionDataType;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionFormat(String partitionFormat) {
            this.partitionFormat = partitionFormat;
            return this;
        }
        public String getPartitionFormat() {
            return this.partitionFormat;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionName(String partitionName) {
            this.partitionName = partitionName;
            return this;
        }
        public String getPartitionName() {
            return this.partitionName;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetDerivedIndexVersionResponseBodyDataPartitions setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataPathList extends TeaModel {
        /**
         * <p>The identifier of the associated atomic metric, which can be passed to the Id parameter of GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomIndexId")
        public Long atomIndexId;

        /**
         * <p>The display name of the business object associated with the path.</p>
         * 
         * <strong>example:</strong>
         * <p>客户</p>
         */
        @NameInMap("BizObjectCn")
        public String bizObjectCn;

        /**
         * <p>The English name of the business object associated with the path.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("BizObjectName")
        public String bizObjectName;

        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The Chinese name used to display the statistical path in the user interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付到客户</p>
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
         * <p>The identifier of the derived metric to which the path belongs, which can be used as the Id parameter for GetDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        @NameInMap("DerivedIndexId")
        public Long derivedIndexId;

        /**
         * <p>Records the business meaning or usage instructions of the statistical path. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment to customer description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The identifier of the associated dimension, which can be used to locate the corresponding dimension table.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimensionId")
        public Long dimensionId;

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
         * <p>The unique identifier of the statistical path within its scope.</p>
         * 
         * <strong>example:</strong>
         * <p>621</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user ID of the user who last modified this record.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The name of the current statistical path, including the source and the traversed dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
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
         * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The Chinese name used to display the business role played by the dimension in the path.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("RoleCn")
        public String roleCn;

        /**
         * <p>Identifies the purpose of the dimension in this relationship, such as buyer or seller.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleName")
        public String roleName;

        /**
         * <p>The development status. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: In development. A submitted item in the development environment must still be published separately to the production environment.</p>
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

        public static GetDerivedIndexVersionResponseBodyDataPathList build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataPathList self = new GetDerivedIndexVersionResponseBodyDataPathList();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setBizObjectCn(String bizObjectCn) {
            this.bizObjectCn = bizObjectCn;
            return this;
        }
        public String getBizObjectCn() {
            return this.bizObjectCn;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setBizObjectName(String bizObjectName) {
            this.bizObjectName = bizObjectName;
            return this;
        }
        public String getBizObjectName() {
            return this.bizObjectName;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setDerivedIndexId(Long derivedIndexId) {
            this.derivedIndexId = derivedIndexId;
            return this;
        }
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setRoleCn(String roleCn) {
            this.roleCn = roleCn;
            return this;
        }
        public String getRoleCn() {
            return this.roleCn;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDerivedIndexVersionResponseBodyDataPathList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataProject extends TeaModel {
        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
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
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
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
         * <p>The Chinese name of the project used for display in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>开发项目</p>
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
         * <p>The identifier of the data source used by the project.</p>
         * 
         * <strong>example:</strong>
         * <p>3010</p>
         */
        @NameInMap("DataSourceId")
        public Long dataSourceId;

        /**
         * <p>The name of the data source associated with the project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_dev</p>
         */
        @NameInMap("DataSourceName")
        public String dataSourceName;

        /**
         * <p>The business meaning or usage instructions of the project. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Development project description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The project environment. Valid values: DEV: Development environment. PROD: Production environment or basic project.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("Env")
        public String env;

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
         * <p>The ID of the project to which the derived metric belongs. Pass this value to ProjectId when calling GetDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the project is a shared computing project. A value of true indicates that the current project uses the shared computing project configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsShareComputerProject")
        public Boolean isShareComputerProject;

        /**
         * <p>The user ID of the user who last modified this record.</p>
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
         * <p>The project mode. A value of BASIC indicates a basic project. A value of DEV_PROD indicates a project with isolated development and production environments.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV_PROD</p>
         */
        @NameInMap("ModeEnum")
        public String modeEnum;

        /**
         * <p>The English name of the project. To display the Chinese name, refer to Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project_dev</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The tag used to identify the namespace of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("NameSpaceTag")
        public String nameSpaceTag;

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
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDerivedIndexVersionResponseBodyDataProject build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataProject self = new GetDerivedIndexVersionResponseBodyDataProject();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataProject setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setDataSourceId(Long dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public Long getDataSourceId() {
            return this.dataSourceId;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setDataSourceName(String dataSourceName) {
            this.dataSourceName = dataSourceName;
            return this;
        }
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setIsShareComputerProject(Boolean isShareComputerProject) {
            this.isShareComputerProject = isShareComputerProject;
            return this;
        }
        public Boolean getIsShareComputerProject() {
            return this.isShareComputerProject;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setModeEnum(String modeEnum) {
            this.modeEnum = modeEnum;
            return this;
        }
        public String getModeEnum() {
            return this.modeEnum;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setNameSpaceTag(String nameSpaceTag) {
            this.nameSpaceTag = nameSpaceTag;
            return this;
        }
        public String getNameSpaceTag() {
            return this.nameSpaceTag;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexVersionResponseBodyDataProject setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataStatPeriod extends TeaModel {
        /**
         * <p>The abbreviation used to identify the statistical window, such as 1d for the last day. Use the period Id for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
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
         * <p>The Chinese name of the statistical period used for display in the console. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>最近1天</p>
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
         * <p>The business meaning or usage instructions of the statistical period. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of the last 1 day</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The end time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. If an expression is used, refer to PeriodEnd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 23:59:59</p>
         */
        @NameInMap("EndTime")
        public String endTime;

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
         * <p>The identifier of the statistical period. When filtering by statistical period, convert this value to a string and place it in the StatPeriod array.</p>
         * 
         * <strong>example:</strong>
         * <p>120023</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user ID of the user who last modified this record.</p>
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
         * <p>Specifies whether a period expression is configured. If the value is true, view the calculation expression of the time window through PeriodStart and PeriodEnd.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>The English name of the statistical period. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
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
         * <p>The end configuration of the statistical window relative to the baseline period. Read this value based on the original period definition.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodEnd")
        public String periodEnd;

        /**
         * <p>The start configuration of the statistical window relative to the baseline period. Read this value based on the original period definition.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodStart")
        public String periodStart;

        /**
         * <p>The calculation period type. Valid values: 1: Day. 2: Hour. 3: Minute. Select the corresponding calculation logic based on the period.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>The start time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. If an expression is used, refer to PeriodStart.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 00:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The ID of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDerivedIndexVersionResponseBodyDataStatPeriod build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataStatPeriod self = new GetDerivedIndexVersionResponseBodyDataStatPeriod();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setPeriodEnd(String periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setPeriodStart(String periodStart) {
            this.periodStart = periodStart;
            return this;
        }
        public String getPeriodStart() {
            return this.periodStart;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetDerivedIndexVersionResponseBodyDataStatPeriod setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyDataVersionDTO extends TeaModel {
        /**
         * <p>The change description provided when this version was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement payment definition</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Indicates whether this version has a publish record. You still need to specify the version number to view the version content.</p>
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
         * <p>The identifier of the version record. Use ModelId and Version when querying version details.</p>
         * 
         * <strong>example:</strong>
         * <p>902</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The identifier of the modeling object corresponding to the current version. Pass this value as Id when querying the details of this version.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The value is DERIVED_INDEX, which indicates that this version belongs to a derived metric.</p>
         * 
         * <strong>example:</strong>
         * <p>DERIVED_INDEX</p>
         */
        @NameInMap("OneDataType")
        public String oneDataType;

        /**
         * <p>The ID of the tenant to which this record belongs.</p>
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
         * <p>After selecting this version, pass the field value as a string to the ModelVersion parameter of the corresponding version details API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetDerivedIndexVersionResponseBodyDataVersionDTO build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyDataVersionDTO self = new GetDerivedIndexVersionResponseBodyDataVersionDTO();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setExistPublished(Boolean existPublished) {
            this.existPublished = existPublished;
            return this;
        }
        public Boolean getExistPublished() {
            return this.existPublished;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setOneDataType(String oneDataType) {
            this.oneDataType = oneDataType;
            return this;
        }
        public String getOneDataType() {
            return this.oneDataType;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public GetDerivedIndexVersionResponseBodyDataVersionDTO setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetDerivedIndexVersionResponseBodyData extends TeaModel {
        /**
         * <p>The user ID of the business owner responsible for the business definition.</p>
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
         * <p>The catalog information of the metric. When filtering by catalog, convert the Id to a string and populate the DerivedIndexFilterCriteria.IndexCatalog array.</p>
         */
        @NameInMap("CatalogDTOS")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataCatalogDTOS> catalogDTOS;

        /**
         * <p>The Chinese name of the derived metric displayed in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>近一天支付笔数</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The metric code saved in the business model. This is different from the outer request status code in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>DPBHKCL04C</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>1: Automatic coding.</li>
         * <li>2: Expert coding.</li>
         * <li>3: External table registration.</li>
         * <li>4: Dedicated for derived metrics.
         * The registration type may be returned when querying history records.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComputeType")
        public Integer computeType;

        /**
         * <p>Indicates whether the metric is materialized. A value of true indicates that the metric is materialized as a field. To check whether a corresponding version exists in the production environment, see HasProd.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConstructionFlag")
        public Boolean constructionFlag;

        /**
         * <p>The information about the data domain to which the metric belongs, including the current level ID, name, and parent data domain ID. You can use this information to locate the business ownership.</p>
         */
        @NameInMap("DataDomain")
        public GetDerivedIndexVersionResponseBodyDataDataDomain dataDomain;

        /**
         * <p>The ID of the data domain to which the resource belongs. This ID is used separately from the business segment ID.</p>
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
         * <p>The data type of the calculation result, such as BIGINT, DOUBLE, or STRING. The specific data type is determined by the metric definition and the computing engine.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The business meaning or usage instructions of the derived metric. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of the number of payments in the last day</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension IDs included in the statistical granularity. If a dimension appears multiple times, it must be distinguished by its role in the path.</p>
         */
        @NameInMap("DimIds")
        public java.util.List<Long> dimIds;

        /**
         * <p>The scheduling frequency. Valid values: 1 (monthly), 2 (weekly), 3 (daily), 4 (hourly), and 5 (minutely). The frequency and statistical period are configured separately.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("DispatchFrequency")
        public Integer dispatchFrequency;

        /**
         * <p>The identifier of the data unit summary table to which the metric belongs. For the segment-level summary table, see UnitSummaryId.</p>
         * 
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("DomainSummaryId")
        public Long domainSummaryId;

        /**
         * <p>The name of the data unit summary logical table associated with the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_all</p>
         */
        @NameInMap("DomainSummaryName")
        public String domainSummaryName;

        /**
         * <p>The identifier of the associated development task when expert coding is used.</p>
         * 
         * <strong>example:</strong>
         * <p>910</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>The name of the development task associated with the metric when expert coding is used.</p>
         * 
         * <strong>example:</strong>
         * <p>payment_daily</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The name of the owner of the associated development task when expert coding is used.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("FileOwnerName")
        public String fileOwnerName;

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
         * <p>The Chinese name of the statistical granularity, which describes the business granularity represented by each aggregation result.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("GranularityCn")
        public String granularityCn;

        /**
         * <p>The ID of the statistical granularity, which identifies the dimensions by which the metric is aggregated. When filtering by granularity, convert this value to a string and pass it to the DerivedIndexFilterCriteria.GranularityId array.</p>
         * 
         * <strong>example:</strong>
         * <p>223551</p>
         */
        @NameInMap("GranularityId")
        public Long granularityId;

        /**
         * <p>Indicates whether a production version is available. A value of true indicates that a corresponding record exists in the production environment. This does not mean that the latest modification has been published.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasProd")
        public Boolean hasProd;

        /**
         * <p>The object ID used to query the details of a derived metric. Pass this value to the Id parameter of GetDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The user ID of the user who last modified this record.</p>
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
         * <p>The data retention period in days.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("LifeCycle")
        public Integer lifeCycle;

        /**
         * <p>The calculation definition of the metric. For auto-coded metrics, this is interpreted in combination with the parent atomic metric, business filter, granularity, and statistical period.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT COUNT(rpc_amount) FROM fct_c21c3ac0af</p>
         */
        @NameInMap("Logic")
        public String logic;

        /**
         * <p>Indicates whether a calculation expression is configured. For auto-coded metrics, view the statistical criteria in combination with the parent atomic metric and path.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>The English name of the derived metric. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ad</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The naming method. Valid values: 0: Generated based on naming conventions. 1: Custom name.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NamingMethod")
        public Integer namingMethod;

        /**
         * <p>Indicates whether the current changes need to be published. A value of true indicates that the changes still require publishing. For dual-environment projects, you must separately complete production publishing after a successful submission.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedPublish")
        public Boolean needPublish;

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
         * <p>The parent atomic metric and its associated business filters and dimension paths. If multiple parent items exist, also check ParentAtomicIndexes.</p>
         */
        @NameInMap("ParentAtomicIndex")
        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndex parentAtomicIndex;

        /**
         * <p>Multiple parent atomic metrics and their respective associated business filters and dimension paths. Read them separately by parent item to avoid mixing business filters from different sources.</p>
         */
        @NameInMap("ParentAtomicIndexes")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes> parentAtomicIndexes;

        /**
         * <p>The logical partitions and their physical column mapping information. You can use this to verify the partition format and the existence of the corresponding columns.</p>
         */
        @NameInMap("Partitions")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataPartitions> partitions;

        /**
         * <p>The configured statistical paths and dimension roles used to view how metrics are associated with statistical granularities. Call GetDerivedIndexOptions to retrieve available paths before creation.</p>
         */
        @NameInMap("PathList")
        public java.util.List<GetDerivedIndexVersionResponseBodyDataPathList> pathList;

        /**
         * <p>The calculation period type. Valid values: 1: Day. 2: Hour. 3: Minute. Select the corresponding calculation logic based on the period.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>This field may be returned for externally registered metrics. The name of the physical table in the catalog. For the specific table identifier, see PhysicalTableGuid.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_all</p>
         */
        @NameInMap("PhysicalCatalogTableName")
        public String physicalCatalogTableName;

        /**
         * <p>This field may be returned for externally registered metrics. The data type of the corresponding physical column, which can be used to verify the metric result mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("PhysicalColumnDataType")
        public String physicalColumnDataType;

        /**
         * <p>This field may be returned for externally registered metrics. The metadata remark of the corresponding physical column.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment amount in the last day</p>
         */
        @NameInMap("PhysicalColumnDesc")
        public String physicalColumnDesc;

        /**
         * <p>This field may be returned for externally registered metrics. Indicates whether the mapped column exists in the corresponding physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PhysicalColumnExist")
        public Boolean physicalColumnExist;

        /**
         * <p>This field may be returned for externally registered metrics. The name of the column in the physical table that corresponds to the metric result.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_amount_1d</p>
         */
        @NameInMap("PhysicalColumnName")
        public String physicalColumnName;

        /**
         * <p>This field may be returned for externally registered metrics. The metadata remark of the associated physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment summary</p>
         */
        @NameInMap("PhysicalTableDesc")
        public String physicalTableDesc;

        /**
         * <p>This field may be returned for externally registered metrics. Indicates whether the associated physical table exists, which does not mean that the table already contains data.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PhysicalTableExist")
        public Boolean physicalTableExist;

        /**
         * <p>This field may be returned for externally registered metrics. Used to identify the associated physical table in the metadata. The actual format depends on the computing engine.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project_dev.dws_all</p>
         */
        @NameInMap("PhysicalTableGuid")
        public String physicalTableGuid;

        /**
         * <p>This field may be returned for externally registered metrics. The data retention period in days for the corresponding physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("PhysicalTableLifeCycle")
        public Integer physicalTableLifeCycle;

        /**
         * <p>This field may be returned for externally registered metrics. The name of the physical table to which the metric results are written or mapped.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_all</p>
         */
        @NameInMap("PhysicalTableName")
        public String physicalTableName;

        /**
         * <p>This field may be returned for externally registered metrics. The identifier of the scheduling node that produces the physical table. This field can be empty if no associated node exists.</p>
         * 
         * <strong>example:</strong>
         * <p>911</p>
         */
        @NameInMap("PhysicalTableNodeId")
        public String physicalTableNodeId;

        /**
         * <p>This field may be returned for externally registered metrics. The display name of the current owner of the corresponding physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("PhysicalTableOwnerName")
        public String physicalTableOwnerName;

        /**
         * <p>The update frequency of the associated physical table. This field may be returned for externally registered metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PhysicalTableUpdateFrequency")
        public String physicalTableUpdateFrequency;

        /**
         * <p>The project to which the derived metric belongs. When querying details, use the Id value as ProjectId and ensure the query environment remains consistent.</p>
         */
        @NameInMap("Project")
        public GetDerivedIndexVersionResponseBodyDataProject project;

        /**
         * <p>The servitization status. Valid values: 0: Not servitized. 1: Servitization succeeded. 2: Servitization failed. This status is independent of the submit status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ServitizationStatus")
        public Integer servitizationStatus;

        /**
         * <p>The mapping of source metrics referenced for calculation. Read the associated string value by key. This field may be empty if no mapping is recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("SourceMetrics")
        public java.util.Map<String, ?> sourceMetrics;

        /**
         * <p>The statistical period used by the metric, including the period identifier, window boundary, and period type.</p>
         */
        @NameInMap("StatPeriod")
        public GetDerivedIndexVersionResponseBodyDataStatPeriod statPeriod;

        /**
         * <p>The development status. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: In development. A submitted item in the development environment must still be published separately to the production environment.</p>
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
         * <p>The identifier of the measurement unit configured for the metric. This field may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>8010</p>
         */
        @NameInMap("UnitId")
        public Long unitId;

        /**
         * <p>The display unit used for the result value. This field may be empty if no unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("UnitName")
        public String unitName;

        /**
         * <p>The identifier of the summary table for the business unit to which the metric belongs. You can verify this value against the table IDs in the summary table list of the same business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("UnitSummaryId")
        public Long unitSummaryId;

        /**
         * <p>The name of the summary logical table for the business unit where the metric resides. This name can be used to identify the associated summary table.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_c21c3ac0aon</p>
         */
        @NameInMap("UnitSummaryName")
        public String unitSummaryName;

        /**
         * <p>The current modeling creation process uses 0 by default. For the specific unit, refer to UnitId and UnitName.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnitType")
        public Long unitType;

        /**
         * <p>The version record selected for this query. Version is the submitted version number, and ModelId is the ID of the modeling object.</p>
         */
        @NameInMap("VersionDTO")
        public GetDerivedIndexVersionResponseBodyDataVersionDTO versionDTO;

        public static GetDerivedIndexVersionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexVersionResponseBodyData self = new GetDerivedIndexVersionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexVersionResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexVersionResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyData setCatalogDTOS(java.util.List<GetDerivedIndexVersionResponseBodyDataCatalogDTOS> catalogDTOS) {
            this.catalogDTOS = catalogDTOS;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataCatalogDTOS> getCatalogDTOS() {
            return this.catalogDTOS;
        }

        public GetDerivedIndexVersionResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexVersionResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetDerivedIndexVersionResponseBodyData setComputeType(Integer computeType) {
            this.computeType = computeType;
            return this;
        }
        public Integer getComputeType() {
            return this.computeType;
        }

        public GetDerivedIndexVersionResponseBodyData setConstructionFlag(Boolean constructionFlag) {
            this.constructionFlag = constructionFlag;
            return this;
        }
        public Boolean getConstructionFlag() {
            return this.constructionFlag;
        }

        public GetDerivedIndexVersionResponseBodyData setDataDomain(GetDerivedIndexVersionResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetDerivedIndexVersionResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetDerivedIndexVersionResponseBodyData setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetDerivedIndexVersionResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexVersionResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetDerivedIndexVersionResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexVersionResponseBodyData setDimIds(java.util.List<Long> dimIds) {
            this.dimIds = dimIds;
            return this;
        }
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        public GetDerivedIndexVersionResponseBodyData setDispatchFrequency(Integer dispatchFrequency) {
            this.dispatchFrequency = dispatchFrequency;
            return this;
        }
        public Integer getDispatchFrequency() {
            return this.dispatchFrequency;
        }

        public GetDerivedIndexVersionResponseBodyData setDomainSummaryId(Long domainSummaryId) {
            this.domainSummaryId = domainSummaryId;
            return this;
        }
        public Long getDomainSummaryId() {
            return this.domainSummaryId;
        }

        public GetDerivedIndexVersionResponseBodyData setDomainSummaryName(String domainSummaryName) {
            this.domainSummaryName = domainSummaryName;
            return this;
        }
        public String getDomainSummaryName() {
            return this.domainSummaryName;
        }

        public GetDerivedIndexVersionResponseBodyData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public GetDerivedIndexVersionResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetDerivedIndexVersionResponseBodyData setFileOwnerName(String fileOwnerName) {
            this.fileOwnerName = fileOwnerName;
            return this;
        }
        public String getFileOwnerName() {
            return this.fileOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexVersionResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexVersionResponseBodyData setGranularityCn(String granularityCn) {
            this.granularityCn = granularityCn;
            return this;
        }
        public String getGranularityCn() {
            return this.granularityCn;
        }

        public GetDerivedIndexVersionResponseBodyData setGranularityId(Long granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public Long getGranularityId() {
            return this.granularityId;
        }

        public GetDerivedIndexVersionResponseBodyData setHasProd(Boolean hasProd) {
            this.hasProd = hasProd;
            return this;
        }
        public Boolean getHasProd() {
            return this.hasProd;
        }

        public GetDerivedIndexVersionResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexVersionResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexVersionResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexVersionResponseBodyData setLifeCycle(Integer lifeCycle) {
            this.lifeCycle = lifeCycle;
            return this;
        }
        public Integer getLifeCycle() {
            return this.lifeCycle;
        }

        public GetDerivedIndexVersionResponseBodyData setLogic(String logic) {
            this.logic = logic;
            return this;
        }
        public String getLogic() {
            return this.logic;
        }

        public GetDerivedIndexVersionResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetDerivedIndexVersionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexVersionResponseBodyData setNamingMethod(Integer namingMethod) {
            this.namingMethod = namingMethod;
            return this;
        }
        public Integer getNamingMethod() {
            return this.namingMethod;
        }

        public GetDerivedIndexVersionResponseBodyData setNeedPublish(Boolean needPublish) {
            this.needPublish = needPublish;
            return this;
        }
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        public GetDerivedIndexVersionResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexVersionResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexVersionResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexVersionResponseBodyData setParentAtomicIndex(GetDerivedIndexVersionResponseBodyDataParentAtomicIndex parentAtomicIndex) {
            this.parentAtomicIndex = parentAtomicIndex;
            return this;
        }
        public GetDerivedIndexVersionResponseBodyDataParentAtomicIndex getParentAtomicIndex() {
            return this.parentAtomicIndex;
        }

        public GetDerivedIndexVersionResponseBodyData setParentAtomicIndexes(java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes> parentAtomicIndexes) {
            this.parentAtomicIndexes = parentAtomicIndexes;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataParentAtomicIndexes> getParentAtomicIndexes() {
            return this.parentAtomicIndexes;
        }

        public GetDerivedIndexVersionResponseBodyData setPartitions(java.util.List<GetDerivedIndexVersionResponseBodyDataPartitions> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataPartitions> getPartitions() {
            return this.partitions;
        }

        public GetDerivedIndexVersionResponseBodyData setPathList(java.util.List<GetDerivedIndexVersionResponseBodyDataPathList> pathList) {
            this.pathList = pathList;
            return this;
        }
        public java.util.List<GetDerivedIndexVersionResponseBodyDataPathList> getPathList() {
            return this.pathList;
        }

        public GetDerivedIndexVersionResponseBodyData setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalCatalogTableName(String physicalCatalogTableName) {
            this.physicalCatalogTableName = physicalCatalogTableName;
            return this;
        }
        public String getPhysicalCatalogTableName() {
            return this.physicalCatalogTableName;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalColumnDataType(String physicalColumnDataType) {
            this.physicalColumnDataType = physicalColumnDataType;
            return this;
        }
        public String getPhysicalColumnDataType() {
            return this.physicalColumnDataType;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalColumnDesc(String physicalColumnDesc) {
            this.physicalColumnDesc = physicalColumnDesc;
            return this;
        }
        public String getPhysicalColumnDesc() {
            return this.physicalColumnDesc;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalColumnName(String physicalColumnName) {
            this.physicalColumnName = physicalColumnName;
            return this;
        }
        public String getPhysicalColumnName() {
            return this.physicalColumnName;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableDesc(String physicalTableDesc) {
            this.physicalTableDesc = physicalTableDesc;
            return this;
        }
        public String getPhysicalTableDesc() {
            return this.physicalTableDesc;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableExist(Boolean physicalTableExist) {
            this.physicalTableExist = physicalTableExist;
            return this;
        }
        public Boolean getPhysicalTableExist() {
            return this.physicalTableExist;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableGuid(String physicalTableGuid) {
            this.physicalTableGuid = physicalTableGuid;
            return this;
        }
        public String getPhysicalTableGuid() {
            return this.physicalTableGuid;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableLifeCycle(Integer physicalTableLifeCycle) {
            this.physicalTableLifeCycle = physicalTableLifeCycle;
            return this;
        }
        public Integer getPhysicalTableLifeCycle() {
            return this.physicalTableLifeCycle;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableName(String physicalTableName) {
            this.physicalTableName = physicalTableName;
            return this;
        }
        public String getPhysicalTableName() {
            return this.physicalTableName;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableNodeId(String physicalTableNodeId) {
            this.physicalTableNodeId = physicalTableNodeId;
            return this;
        }
        public String getPhysicalTableNodeId() {
            return this.physicalTableNodeId;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableOwnerName(String physicalTableOwnerName) {
            this.physicalTableOwnerName = physicalTableOwnerName;
            return this;
        }
        public String getPhysicalTableOwnerName() {
            return this.physicalTableOwnerName;
        }

        public GetDerivedIndexVersionResponseBodyData setPhysicalTableUpdateFrequency(String physicalTableUpdateFrequency) {
            this.physicalTableUpdateFrequency = physicalTableUpdateFrequency;
            return this;
        }
        public String getPhysicalTableUpdateFrequency() {
            return this.physicalTableUpdateFrequency;
        }

        public GetDerivedIndexVersionResponseBodyData setProject(GetDerivedIndexVersionResponseBodyDataProject project) {
            this.project = project;
            return this;
        }
        public GetDerivedIndexVersionResponseBodyDataProject getProject() {
            return this.project;
        }

        public GetDerivedIndexVersionResponseBodyData setServitizationStatus(Integer servitizationStatus) {
            this.servitizationStatus = servitizationStatus;
            return this;
        }
        public Integer getServitizationStatus() {
            return this.servitizationStatus;
        }

        public GetDerivedIndexVersionResponseBodyData setSourceMetrics(java.util.Map<String, ?> sourceMetrics) {
            this.sourceMetrics = sourceMetrics;
            return this;
        }
        public java.util.Map<String, ?> getSourceMetrics() {
            return this.sourceMetrics;
        }

        public GetDerivedIndexVersionResponseBodyData setStatPeriod(GetDerivedIndexVersionResponseBodyDataStatPeriod statPeriod) {
            this.statPeriod = statPeriod;
            return this;
        }
        public GetDerivedIndexVersionResponseBodyDataStatPeriod getStatPeriod() {
            return this.statPeriod;
        }

        public GetDerivedIndexVersionResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDerivedIndexVersionResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDerivedIndexVersionResponseBodyData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public GetDerivedIndexVersionResponseBodyData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public GetDerivedIndexVersionResponseBodyData setUnitSummaryId(Long unitSummaryId) {
            this.unitSummaryId = unitSummaryId;
            return this;
        }
        public Long getUnitSummaryId() {
            return this.unitSummaryId;
        }

        public GetDerivedIndexVersionResponseBodyData setUnitSummaryName(String unitSummaryName) {
            this.unitSummaryName = unitSummaryName;
            return this;
        }
        public String getUnitSummaryName() {
            return this.unitSummaryName;
        }

        public GetDerivedIndexVersionResponseBodyData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

        public GetDerivedIndexVersionResponseBodyData setVersionDTO(GetDerivedIndexVersionResponseBodyDataVersionDTO versionDTO) {
            this.versionDTO = versionDTO;
            return this;
        }
        public GetDerivedIndexVersionResponseBodyDataVersionDTO getVersionDTO() {
            return this.versionDTO;
        }

    }

}
