// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is normal.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The details of the derived metric queried in this request. The content is determined by both Env and QueryDraft.</p>
     */
    @NameInMap("Data")
    public GetDerivedIndexResponseBodyData data;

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

    public static GetDerivedIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexResponseBody self = new GetDerivedIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetDerivedIndexResponseBody setData(GetDerivedIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDerivedIndexResponseBodyData getData() {
        return this.data;
    }

    public GetDerivedIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetDerivedIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetDerivedIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDerivedIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetDerivedIndexResponseBodyDataCatalogDTOS extends TeaModel {
        /**
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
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
         * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the metric catalog displayed in the console. For the English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>Sample User</p>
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
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>Sample User</p>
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
         * <p>Sample User</p>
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

        public static GetDerivedIndexResponseBodyDataCatalogDTOS build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataCatalogDTOS self = new GetDerivedIndexResponseBodyDataCatalogDTOS();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexResponseBodyDataCatalogDTOS setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexResponseBodyDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation of the data domain configuration. You can use this abbreviation to identify the data domain part in the naming.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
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
         * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the data domain displayed in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>The Chinese path that includes the parent data domain names.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction/Payment</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The English path that includes the parent data domain names.</p>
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
         * <p>Sample User</p>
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
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>Sample User</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The ID of the direct parent data domain when building the data domain hierarchy. Top-level data domains may not have a parent.</p>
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

        public static GetDerivedIndexResponseBodyDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataDataDomain self = new GetDerivedIndexResponseBodyDataDataDomain();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetDerivedIndexResponseBodyDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>买家维度</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. This is used as the ModelId when querying GetDimTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>The name of the dimension pointed to by the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("DimName")
        public String dimName;

        /**
         * <p>The path from the source table to the destination dimension. When creating, use the actual available paths returned by GetDerivedIndexOptions.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The role used to differentiate multiple references to the same dimension within the same granularity. This must be specified when the same dimension is referenced repeatedly. Leave it empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths self = new GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class GetDerivedIndexResponseBodyDataParentAtomicIndex extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. You can use this value to query GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business filter associated with the current logic. Pass this value as the Id parameter when querying GetBizCondition for filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The statistical paths from the current parent metric to each dimension. Roles are required for differentiation only when the same dimension appears multiple times in the granularity.</p>
         */
        @NameInMap("DimPaths")
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths> dimPaths;

        public static GetDerivedIndexResponseBodyDataParentAtomicIndex build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataParentAtomicIndex self = new GetDerivedIndexResponseBodyDataParentAtomicIndex();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndex setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndex setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndex setDimPaths(java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>买家维度</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. This is used as the ModelId when querying GetDimTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>The name of the dimension pointed to by the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("DimName")
        public String dimName;

        /**
         * <p>The path from the source table to the destination dimension. When creating, use the actual available paths returned by GetDerivedIndexOptions.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The role used to differentiate multiple references to the same dimension within the same granularity. This must be specified when the same dimension is referenced repeatedly. Leave it empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths self = new GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class GetDerivedIndexResponseBodyDataParentAtomicIndexes extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. You can use this value to query GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business filter associated with the current logic. Pass this value as the Id parameter when querying GetBizCondition for filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        /**
         * <p>The statistical paths from the current parent metric to each dimension. Roles are required for differentiation only when the same dimension appears multiple times in the granularity.</p>
         */
        @NameInMap("DimPaths")
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths> dimPaths;

        public static GetDerivedIndexResponseBodyDataParentAtomicIndexes build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataParentAtomicIndexes self = new GetDerivedIndexResponseBodyDataParentAtomicIndexes();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexes setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexes setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public GetDerivedIndexResponseBodyDataParentAtomicIndexes setDimPaths(java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexesDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class GetDerivedIndexResponseBodyDataPartitions extends TeaModel {
        /**
         * <p>The identifier of the partition field in the corresponding materialized field or aggregate table attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>223398</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The meaning of the logical partition field used for display purposes.</p>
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
         * <p>The time partition type. This applies only to time partitions. Valid values:</p>
         * <ul>
         * <li>1: daily partition</li>
         * <li>2: hourly partition</li>
         * <li>3: minute partition</li>
         * </ul>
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

        public static GetDerivedIndexResponseBodyDataPartitions build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataPartitions self = new GetDerivedIndexResponseBodyDataPartitions();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataPartitions setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionCn(String partitionCn) {
            this.partitionCn = partitionCn;
            return this;
        }
        public String getPartitionCn() {
            return this.partitionCn;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionColumnDataType(String partitionColumnDataType) {
            this.partitionColumnDataType = partitionColumnDataType;
            return this;
        }
        public String getPartitionColumnDataType() {
            return this.partitionColumnDataType;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionColumnDesc(String partitionColumnDesc) {
            this.partitionColumnDesc = partitionColumnDesc;
            return this;
        }
        public String getPartitionColumnDesc() {
            return this.partitionColumnDesc;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionColumnName(String partitionColumnName) {
            this.partitionColumnName = partitionColumnName;
            return this;
        }
        public String getPartitionColumnName() {
            return this.partitionColumnName;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionDataType(String partitionDataType) {
            this.partitionDataType = partitionDataType;
            return this;
        }
        public String getPartitionDataType() {
            return this.partitionDataType;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionFormat(String partitionFormat) {
            this.partitionFormat = partitionFormat;
            return this;
        }
        public String getPartitionFormat() {
            return this.partitionFormat;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionName(String partitionName) {
            this.partitionName = partitionName;
            return this;
        }
        public String getPartitionName() {
            return this.partitionName;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetDerivedIndexResponseBodyDataPartitions setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

    }

    public static class GetDerivedIndexResponseBodyDataPathList extends TeaModel {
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
         * <p>Customer</p>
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
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The name used to display the statistical path in the user interface. For the corresponding English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment to customer</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>The name used to display the business role played by the dimension in the path.</p>
         * 
         * <strong>example:</strong>
         * <p>Buyer</p>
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
         * <p>Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: In development.
         * After submission in the development environment, the path must still be separately published to the production environment.</li>
         * </ul>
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

        public static GetDerivedIndexResponseBodyDataPathList build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataPathList self = new GetDerivedIndexResponseBodyDataPathList();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataPathList setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public GetDerivedIndexResponseBodyDataPathList setBizObjectCn(String bizObjectCn) {
            this.bizObjectCn = bizObjectCn;
            return this;
        }
        public String getBizObjectCn() {
            return this.bizObjectCn;
        }

        public GetDerivedIndexResponseBodyDataPathList setBizObjectName(String bizObjectName) {
            this.bizObjectName = bizObjectName;
            return this;
        }
        public String getBizObjectName() {
            return this.bizObjectName;
        }

        public GetDerivedIndexResponseBodyDataPathList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyDataPathList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyDataPathList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyDataPathList setDerivedIndexId(Long derivedIndexId) {
            this.derivedIndexId = derivedIndexId;
            return this;
        }
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        public GetDerivedIndexResponseBodyDataPathList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyDataPathList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDerivedIndexResponseBodyDataPathList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyDataPathList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyDataPathList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyDataPathList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyDataPathList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyDataPathList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyDataPathList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyDataPathList setRoleCn(String roleCn) {
            this.roleCn = roleCn;
            return this;
        }
        public String getRoleCn() {
            return this.roleCn;
        }

        public GetDerivedIndexResponseBodyDataPathList setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

        public GetDerivedIndexResponseBodyDataPathList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDerivedIndexResponseBodyDataPathList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexResponseBodyDataProject extends TeaModel {
        /**
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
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
         * <p>The Chinese name of the business unit used for display. Use BizUnitId for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction</p>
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
         * <p>The Chinese name of the project used for UI display. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>开发项目</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>The business meaning or usage instructions of the project. This field can be empty if left blank.</p>
         * 
         * <strong>example:</strong>
         * <p>Development project description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The environment of the project. A value of DEV indicates a development environment, and a value of PROD indicates a production environment or a basic project.</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The project mode. A value of BASIC indicates a basic project, and a value of DEV_PROD indicates a project with isolated development and production environments.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV_PROD</p>
         */
        @NameInMap("ModeEnum")
        public String modeEnum;

        /**
         * <p>The English name of the project. To display the Chinese name, use the Cn field.</p>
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
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>Sample User</p>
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
         * <p>Sample User</p>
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

        public static GetDerivedIndexResponseBodyDataProject build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataProject self = new GetDerivedIndexResponseBodyDataProject();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataProject setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyDataProject setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexResponseBodyDataProject setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetDerivedIndexResponseBodyDataProject setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDerivedIndexResponseBodyDataProject setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public GetDerivedIndexResponseBodyDataProject setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyDataProject setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyDataProject setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexResponseBodyDataProject setDataSourceId(Long dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public Long getDataSourceId() {
            return this.dataSourceId;
        }

        public GetDerivedIndexResponseBodyDataProject setDataSourceName(String dataSourceName) {
            this.dataSourceName = dataSourceName;
            return this;
        }
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        public GetDerivedIndexResponseBodyDataProject setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyDataProject setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public GetDerivedIndexResponseBodyDataProject setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyDataProject setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyDataProject setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyDataProject setIsShareComputerProject(Boolean isShareComputerProject) {
            this.isShareComputerProject = isShareComputerProject;
            return this;
        }
        public Boolean getIsShareComputerProject() {
            return this.isShareComputerProject;
        }

        public GetDerivedIndexResponseBodyDataProject setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyDataProject setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexResponseBodyDataProject setModeEnum(String modeEnum) {
            this.modeEnum = modeEnum;
            return this;
        }
        public String getModeEnum() {
            return this.modeEnum;
        }

        public GetDerivedIndexResponseBodyDataProject setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyDataProject setNameSpaceTag(String nameSpaceTag) {
            this.nameSpaceTag = nameSpaceTag;
            return this;
        }
        public String getNameSpaceTag() {
            return this.nameSpaceTag;
        }

        public GetDerivedIndexResponseBodyDataProject setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyDataProject setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexResponseBodyDataProject setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyDataProject setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexResponseBodyDataProject setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexResponseBodyDataStatPeriod extends TeaModel {
        /**
         * <p>The abbreviation used to identify the statistical window, such as 1d for the last day. Use the period ID for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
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
         * <p>The Chinese name of the statistical period used for UI display. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>最近1天</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>The business meaning or usage instructions of the statistical period. This field can be empty if left blank.</p>
         * 
         * <strong>example:</strong>
         * <p>Last 1 day description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The end point of the specified time range, in the format of yyyy-MM-dd HH:mm:ss. To use an expression, see PeriodEnd.</p>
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
         * <p>The identifier of the statistical period. When filtering by statistical period, convert it to a string and place it in the StatPeriod array.</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>Specifies whether a period expression is configured. If the value is true, you can view the calculation expression of the time window by using PeriodStart and PeriodEnd.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogicSwitch")
        public Boolean logicSwitch;

        /**
         * <p>The English name that identifies the statistical period. To display the Chinese name, refer to Cn.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>Sample User</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The end configuration of the statistical window relative to the baseline period. This value is read based on the original period definition.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodEnd")
        public String periodEnd;

        /**
         * <p>The start configuration of the statistical window relative to the baseline period. This value is read based on the original period definition.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;${bizdate}&quot;</p>
         */
        @NameInMap("PeriodStart")
        public String periodStart;

        /**
         * <p>Valid values:</p>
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
         * <p>The start point of the specified time range, in the format of yyyy-MM-dd HH:mm:ss. To use an expression, see PeriodStart.</p>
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

        public static GetDerivedIndexResponseBodyDataStatPeriod build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyDataStatPeriod self = new GetDerivedIndexResponseBodyDataStatPeriod();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setPeriodEnd(String periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setPeriodStart(String periodStart) {
            this.periodStart = periodStart;
            return this;
        }
        public String getPeriodStart() {
            return this.periodStart;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetDerivedIndexResponseBodyDataStatPeriod setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDerivedIndexResponseBodyData extends TeaModel {
        /**
         * <p>The user ID of the business owner who is responsible for the business definition.</p>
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
         * <p>The catalog information of the metric. When filtering by catalog, convert Id to a string and populate the DerivedIndexFilterCriteria.IndexCatalog array.</p>
         */
        @NameInMap("CatalogDTOS")
        public java.util.List<GetDerivedIndexResponseBodyDataCatalogDTOS> catalogDTOS;

        /**
         * <p>The Chinese name of the derived metric displayed in the console. For the English name, refer to Name.</p>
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
         * <p>The calculation method. Valid values: 1: automatic encoding, 2: expert encoding, 3: external table registration, 4: dedicated for derived metrics. The registration type may be returned when you query history records.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComputeType")
        public Integer computeType;

        /**
         * <p>Indicates whether the metric is materialized as a field. A value of true indicates that the metric is materialized. To check whether a corresponding version exists in the production environment, refer to HasProd.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConstructionFlag")
        public Boolean constructionFlag;

        /**
         * <p>The information about the data domain to which the metric belongs, including the ID and name of the current level and the ID of the parent data domain. You can use this information to locate the business ownership.</p>
         */
        @NameInMap("DataDomain")
        public GetDerivedIndexResponseBodyDataDataDomain dataDomain;

        /**
         * <p>The ID of the data domain to which the object belongs. This ID is used separately from the business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>The user ID of the data owner who is responsible for data management.</p>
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
         * <p>The scheduling frequency. Valid values: 1: Monthly. 2: Weekly. 3: Daily. 4: Hourly. 5: Minutely. The frequency and statistical period are configured separately.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("DispatchFrequency")
        public Integer dispatchFrequency;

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
         * <p>Sample User</p>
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
         * <p>The business granularity represented by each aggregated result.</p>
         * 
         * <strong>example:</strong>
         * <p>Buyer</p>
         */
        @NameInMap("GranularityCn")
        public String granularityCn;

        /**
         * <p>The dimensions by which the metric is aggregated. When filtering by granularity, convert this value to a string and pass it to the DerivedIndexFilterCriteria.GranularityId array.</p>
         * 
         * <strong>example:</strong>
         * <p>223551</p>
         */
        @NameInMap("GranularityId")
        public Long granularityId;

        /**
         * <p>Indicates whether a corresponding record exists in the production environment. A value of true does not mean that the latest modification has been published.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasProd")
        public Boolean hasProd;

        /**
         * <p>The object ID used to query the details of the derived metric. Pass this value to the Id parameter of GetDerivedIndex.</p>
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
         * <p>Sample User</p>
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
         * <p>The calculation definition of the metric. During automatic coding, it is interpreted in combination with the parent atomic metric, business filter, granularity, and statistical period.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT COUNT(rpc_amount) FROM fct_c21c3ac0af</p>
         */
        @NameInMap("Logic")
        public String logic;

        /**
         * <p>Indicates whether a calculation expression is configured. For automatically coded metrics, the statistical scope can be viewed in combination with the parent atomic metric and path.</p>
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
         * <p>The naming method. Valid values:</p>
         * <ul>
         * <li>0: generated based on naming conventions</li>
         * <li>1: custom name</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NamingMethod")
        public Integer namingMethod;

        /**
         * <p>Indicates whether the current changes require publishing. A value of true indicates that publishing is required. For dual-environment projects, production publishing must be completed separately after a successful submission.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedPublish")
        public Boolean needPublish;

        /**
         * <p>The user ID of the O&amp;M owner who is responsible for daily operations and maintenance.</p>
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
         * <p>Sample User</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The parent atomic metric and its associated business filters and dimension paths. If multiple parent items exist, also check ParentAtomicIndexes.</p>
         */
        @NameInMap("ParentAtomicIndex")
        public GetDerivedIndexResponseBodyDataParentAtomicIndex parentAtomicIndex;

        /**
         * <p>Multiple parent atomic metrics and their respective associated business filters and dimension paths. Read them separately by parent item to avoid mixing filters from different sources.</p>
         */
        @NameInMap("ParentAtomicIndexes")
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexes> parentAtomicIndexes;

        /**
         * <p>The logical partitions and their physical column mapping information. You can use this to verify the partition format and the existence of the corresponding columns.</p>
         */
        @NameInMap("Partitions")
        public java.util.List<GetDerivedIndexResponseBodyDataPartitions> partitions;

        /**
         * <p>The configured statistical paths and dimension roles used to view how metrics are associated with statistical granularities. Call GetDerivedIndexOptions to obtain available paths before creation.</p>
         */
        @NameInMap("PathList")
        public java.util.List<GetDerivedIndexResponseBodyDataPathList> pathList;

        /**
         * <p>Valid values:</p>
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
         * <p>This field may be returned for externally registered metrics. The metadata description of the corresponding physical column.</p>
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
         * <p>This field may be returned for externally registered metrics. The metadata description of the associated physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment summary</p>
         */
        @NameInMap("PhysicalTableDesc")
        public String physicalTableDesc;

        /**
         * <p>This field may be returned for externally registered metrics. Indicates whether the associated physical table exists. This does not indicate whether the table contains data.</p>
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
         * <p>This field may be returned for externally registered metrics. The name of the physical table to which the metric result is written or mapped.</p>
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
         * <p>Sample User</p>
         */
        @NameInMap("PhysicalTableOwnerName")
        public String physicalTableOwnerName;

        /**
         * <p>This field may be returned for externally registered metrics. Indicates the update cycle of the associated physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PhysicalTableUpdateFrequency")
        public String physicalTableUpdateFrequency;

        /**
         * <p>The project to which the derived metric belongs. When querying details, use the Id here as the ProjectId and ensure the query environment remains consistent.</p>
         */
        @NameInMap("Project")
        public GetDerivedIndexResponseBodyDataProject project;

        /**
         * <p>The servitization status. Valid values: 0: Not servitized. 1: Servitization successful. 2: Servitization failed. This status is independent of the development submission status.</p>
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
         * <p>The statistical period used by the metric, including the period identifier, window boundaries, and period type.</p>
         */
        @NameInMap("StatPeriod")
        public GetDerivedIndexResponseBodyDataStatPeriod statPeriod;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: In development.
         * After submission in the development environment, the path must still be separately published to the production environment.</li>
         * </ul>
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
         * <p>The identifier of the measurement unit configured for the metric. This value may be empty if no measurement unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>8010</p>
         */
        @NameInMap("UnitId")
        public Long unitId;

        /**
         * <p>The display unit used for the result value. This value may be empty if no display unit is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("UnitName")
        public String unitName;

        /**
         * <p>The identifier of the aggregate table for the business unit to which the metric belongs. You can verify it against the table IDs in the aggregate table list of the same business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("UnitSummaryId")
        public Long unitSummaryId;

        /**
         * <p>The name of the aggregate logical table for the business unit where the metric resides. You can use it to identify the associated aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_c21c3ac0aon</p>
         */
        @NameInMap("UnitSummaryName")
        public String unitSummaryName;

        /**
         * <p>The current modeling creation process uses 0 by default. For specific units, refer to UnitId and UnitName.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnitType")
        public Long unitType;

        public static GetDerivedIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDerivedIndexResponseBodyData self = new GetDerivedIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDerivedIndexResponseBodyData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDerivedIndexResponseBodyData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDerivedIndexResponseBodyData setCatalogDTOS(java.util.List<GetDerivedIndexResponseBodyDataCatalogDTOS> catalogDTOS) {
            this.catalogDTOS = catalogDTOS;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataCatalogDTOS> getCatalogDTOS() {
            return this.catalogDTOS;
        }

        public GetDerivedIndexResponseBodyData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDerivedIndexResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetDerivedIndexResponseBodyData setComputeType(Integer computeType) {
            this.computeType = computeType;
            return this;
        }
        public Integer getComputeType() {
            return this.computeType;
        }

        public GetDerivedIndexResponseBodyData setConstructionFlag(Boolean constructionFlag) {
            this.constructionFlag = constructionFlag;
            return this;
        }
        public Boolean getConstructionFlag() {
            return this.constructionFlag;
        }

        public GetDerivedIndexResponseBodyData setDataDomain(GetDerivedIndexResponseBodyDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetDerivedIndexResponseBodyDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetDerivedIndexResponseBodyData setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetDerivedIndexResponseBodyData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDerivedIndexResponseBodyData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDerivedIndexResponseBodyData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetDerivedIndexResponseBodyData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDerivedIndexResponseBodyData setDimIds(java.util.List<Long> dimIds) {
            this.dimIds = dimIds;
            return this;
        }
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        public GetDerivedIndexResponseBodyData setDispatchFrequency(Integer dispatchFrequency) {
            this.dispatchFrequency = dispatchFrequency;
            return this;
        }
        public Integer getDispatchFrequency() {
            return this.dispatchFrequency;
        }

        public GetDerivedIndexResponseBodyData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public GetDerivedIndexResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetDerivedIndexResponseBodyData setFileOwnerName(String fileOwnerName) {
            this.fileOwnerName = fileOwnerName;
            return this;
        }
        public String getFileOwnerName() {
            return this.fileOwnerName;
        }

        public GetDerivedIndexResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDerivedIndexResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDerivedIndexResponseBodyData setGranularityCn(String granularityCn) {
            this.granularityCn = granularityCn;
            return this;
        }
        public String getGranularityCn() {
            return this.granularityCn;
        }

        public GetDerivedIndexResponseBodyData setGranularityId(Long granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public Long getGranularityId() {
            return this.granularityId;
        }

        public GetDerivedIndexResponseBodyData setHasProd(Boolean hasProd) {
            this.hasProd = hasProd;
            return this;
        }
        public Boolean getHasProd() {
            return this.hasProd;
        }

        public GetDerivedIndexResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDerivedIndexResponseBodyData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDerivedIndexResponseBodyData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDerivedIndexResponseBodyData setLifeCycle(Integer lifeCycle) {
            this.lifeCycle = lifeCycle;
            return this;
        }
        public Integer getLifeCycle() {
            return this.lifeCycle;
        }

        public GetDerivedIndexResponseBodyData setLogic(String logic) {
            this.logic = logic;
            return this;
        }
        public String getLogic() {
            return this.logic;
        }

        public GetDerivedIndexResponseBodyData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public GetDerivedIndexResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDerivedIndexResponseBodyData setNamingMethod(Integer namingMethod) {
            this.namingMethod = namingMethod;
            return this;
        }
        public Integer getNamingMethod() {
            return this.namingMethod;
        }

        public GetDerivedIndexResponseBodyData setNeedPublish(Boolean needPublish) {
            this.needPublish = needPublish;
            return this;
        }
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        public GetDerivedIndexResponseBodyData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDerivedIndexResponseBodyData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDerivedIndexResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDerivedIndexResponseBodyData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDerivedIndexResponseBodyData setParentAtomicIndex(GetDerivedIndexResponseBodyDataParentAtomicIndex parentAtomicIndex) {
            this.parentAtomicIndex = parentAtomicIndex;
            return this;
        }
        public GetDerivedIndexResponseBodyDataParentAtomicIndex getParentAtomicIndex() {
            return this.parentAtomicIndex;
        }

        public GetDerivedIndexResponseBodyData setParentAtomicIndexes(java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexes> parentAtomicIndexes) {
            this.parentAtomicIndexes = parentAtomicIndexes;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataParentAtomicIndexes> getParentAtomicIndexes() {
            return this.parentAtomicIndexes;
        }

        public GetDerivedIndexResponseBodyData setPartitions(java.util.List<GetDerivedIndexResponseBodyDataPartitions> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataPartitions> getPartitions() {
            return this.partitions;
        }

        public GetDerivedIndexResponseBodyData setPathList(java.util.List<GetDerivedIndexResponseBodyDataPathList> pathList) {
            this.pathList = pathList;
            return this;
        }
        public java.util.List<GetDerivedIndexResponseBodyDataPathList> getPathList() {
            return this.pathList;
        }

        public GetDerivedIndexResponseBodyData setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetDerivedIndexResponseBodyData setPhysicalCatalogTableName(String physicalCatalogTableName) {
            this.physicalCatalogTableName = physicalCatalogTableName;
            return this;
        }
        public String getPhysicalCatalogTableName() {
            return this.physicalCatalogTableName;
        }

        public GetDerivedIndexResponseBodyData setPhysicalColumnDataType(String physicalColumnDataType) {
            this.physicalColumnDataType = physicalColumnDataType;
            return this;
        }
        public String getPhysicalColumnDataType() {
            return this.physicalColumnDataType;
        }

        public GetDerivedIndexResponseBodyData setPhysicalColumnDesc(String physicalColumnDesc) {
            this.physicalColumnDesc = physicalColumnDesc;
            return this;
        }
        public String getPhysicalColumnDesc() {
            return this.physicalColumnDesc;
        }

        public GetDerivedIndexResponseBodyData setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        public GetDerivedIndexResponseBodyData setPhysicalColumnName(String physicalColumnName) {
            this.physicalColumnName = physicalColumnName;
            return this;
        }
        public String getPhysicalColumnName() {
            return this.physicalColumnName;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableDesc(String physicalTableDesc) {
            this.physicalTableDesc = physicalTableDesc;
            return this;
        }
        public String getPhysicalTableDesc() {
            return this.physicalTableDesc;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableExist(Boolean physicalTableExist) {
            this.physicalTableExist = physicalTableExist;
            return this;
        }
        public Boolean getPhysicalTableExist() {
            return this.physicalTableExist;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableGuid(String physicalTableGuid) {
            this.physicalTableGuid = physicalTableGuid;
            return this;
        }
        public String getPhysicalTableGuid() {
            return this.physicalTableGuid;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableLifeCycle(Integer physicalTableLifeCycle) {
            this.physicalTableLifeCycle = physicalTableLifeCycle;
            return this;
        }
        public Integer getPhysicalTableLifeCycle() {
            return this.physicalTableLifeCycle;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableName(String physicalTableName) {
            this.physicalTableName = physicalTableName;
            return this;
        }
        public String getPhysicalTableName() {
            return this.physicalTableName;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableNodeId(String physicalTableNodeId) {
            this.physicalTableNodeId = physicalTableNodeId;
            return this;
        }
        public String getPhysicalTableNodeId() {
            return this.physicalTableNodeId;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableOwnerName(String physicalTableOwnerName) {
            this.physicalTableOwnerName = physicalTableOwnerName;
            return this;
        }
        public String getPhysicalTableOwnerName() {
            return this.physicalTableOwnerName;
        }

        public GetDerivedIndexResponseBodyData setPhysicalTableUpdateFrequency(String physicalTableUpdateFrequency) {
            this.physicalTableUpdateFrequency = physicalTableUpdateFrequency;
            return this;
        }
        public String getPhysicalTableUpdateFrequency() {
            return this.physicalTableUpdateFrequency;
        }

        public GetDerivedIndexResponseBodyData setProject(GetDerivedIndexResponseBodyDataProject project) {
            this.project = project;
            return this;
        }
        public GetDerivedIndexResponseBodyDataProject getProject() {
            return this.project;
        }

        public GetDerivedIndexResponseBodyData setServitizationStatus(Integer servitizationStatus) {
            this.servitizationStatus = servitizationStatus;
            return this;
        }
        public Integer getServitizationStatus() {
            return this.servitizationStatus;
        }

        public GetDerivedIndexResponseBodyData setSourceMetrics(java.util.Map<String, ?> sourceMetrics) {
            this.sourceMetrics = sourceMetrics;
            return this;
        }
        public java.util.Map<String, ?> getSourceMetrics() {
            return this.sourceMetrics;
        }

        public GetDerivedIndexResponseBodyData setStatPeriod(GetDerivedIndexResponseBodyDataStatPeriod statPeriod) {
            this.statPeriod = statPeriod;
            return this;
        }
        public GetDerivedIndexResponseBodyDataStatPeriod getStatPeriod() {
            return this.statPeriod;
        }

        public GetDerivedIndexResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDerivedIndexResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDerivedIndexResponseBodyData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public GetDerivedIndexResponseBodyData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public GetDerivedIndexResponseBodyData setUnitSummaryId(Long unitSummaryId) {
            this.unitSummaryId = unitSummaryId;
            return this;
        }
        public Long getUnitSummaryId() {
            return this.unitSummaryId;
        }

        public GetDerivedIndexResponseBodyData setUnitSummaryName(String unitSummaryName) {
            this.unitSummaryName = unitSummaryName;
            return this;
        }
        public String getUnitSummaryName() {
            return this.unitSummaryName;
        }

        public GetDerivedIndexResponseBodyData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

    }

}
