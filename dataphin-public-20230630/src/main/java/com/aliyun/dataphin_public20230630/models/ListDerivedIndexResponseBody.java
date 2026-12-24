// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListDerivedIndexResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated results of derived metrics. The record list is in Data.Data, and the total count is in Data.TotalCount.</p>
     */
    @NameInMap("Data")
    public ListDerivedIndexResponseBodyData data;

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

    public static ListDerivedIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDerivedIndexResponseBody self = new ListDerivedIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDerivedIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListDerivedIndexResponseBody setData(ListDerivedIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDerivedIndexResponseBodyData getData() {
        return this.data;
    }

    public ListDerivedIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListDerivedIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListDerivedIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDerivedIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListDerivedIndexResponseBodyDataDataCatalogDTOS extends TeaModel {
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
         * <p>The identifier of the business unit to which the record belongs. It can be used to limit the scope of list queries.</p>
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
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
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
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static ListDerivedIndexResponseBodyDataDataCatalogDTOS build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataCatalogDTOS self = new ListDerivedIndexResponseBodyDataDataCatalogDTOS();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListDerivedIndexResponseBodyDataDataCatalogDTOS setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataDataDomain extends TeaModel {
        /**
         * <p>The English abbreviation of the data domain configuration. It can be used to identify the data domain part in the naming.</p>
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
         * <p>The identifier of the business unit to which the record belongs. It can be used to limit the scope of list queries.</p>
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
         * <p>The description of the data domain, which records its business meaning or usage instructions. This field can be left empty.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The full Chinese path of the data domain, including the names of its parent data domains.</p>
         * 
         * <strong>example:</strong>
         * <p>交易/支付</p>
         */
        @NameInMap("FullCn")
        public String fullCn;

        /**
         * <p>The full English path of the data domain, including the names of its parent data domains.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The English name of the data domain. To display the Chinese name, use the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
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
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The ID of the direct parent data domain when building the data domain hierarchy. Top-level data domains may not have a parent.</p>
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

        public static ListDerivedIndexResponseBodyDataDataDataDomain build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataDataDomain self = new ListDerivedIndexResponseBodyDataDataDataDomain();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public ListDerivedIndexResponseBodyDataDataDataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>Buyer dimension</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. It is used as the ModelId when querying GetDimTable.</p>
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
         * <p>Differentiates each reference when the same dimension is repeatedly referenced within the same granularity. It must be specified in this case. It is usually left empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths self = new ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataParentAtomicIndex extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. You can use this value to query GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business condition associated with the current logic. It is passed as the Id to GetBizCondition when querying business conditions.</p>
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
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths> dimPaths;

        public static ListDerivedIndexResponseBodyDataDataParentAtomicIndex build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataParentAtomicIndex self = new ListDerivedIndexResponseBodyDataDataParentAtomicIndex();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndex setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndex setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndex setDimPaths(java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths extends TeaModel {
        /**
         * <p>The display name of the destination dimension for the current statistical path.</p>
         * 
         * <strong>example:</strong>
         * <p>Buyer dimension</p>
         */
        @NameInMap("DimCn")
        public String dimCn;

        /**
         * <p>The identifier of the dimension table associated with the path. It is used as the ModelId when querying GetDimTable.</p>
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
         * <p>Differentiates each reference when the same dimension is repeatedly referenced within the same granularity. It must be specified in this case. It is usually left empty in other scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        public static ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths self = new ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths setDimCn(String dimCn) {
            this.dimCn = dimCn;
            return this;
        }
        public String getDimCn() {
            return this.dimCn;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths setDimName(String dimName) {
            this.dimName = dimName;
            return this;
        }
        public String getDimName() {
            return this.dimName;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataParentAtomicIndexes extends TeaModel {
        /**
         * <p>The atomic metric that serves as the calculation basis for the derived metric. You can use this value to query GetAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>The business condition associated with the current logic. It is passed as the Id to GetBizCondition when querying business conditions.</p>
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
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths> dimPaths;

        public static ListDerivedIndexResponseBodyDataDataParentAtomicIndexes build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataParentAtomicIndexes self = new ListDerivedIndexResponseBodyDataDataParentAtomicIndexes();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexes setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexes setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        public ListDerivedIndexResponseBodyDataDataParentAtomicIndexes setDimPaths(java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths> dimPaths) {
            this.dimPaths = dimPaths;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexesDimPaths> getDimPaths() {
            return this.dimPaths;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataPartitions extends TeaModel {
        /**
         * <p>The identifier of the partition field in the corresponding materialized field or aggregate table attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>223398</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The meaning of the logical partition field for display purposes.</p>
         * 
         * <strong>example:</strong>
         * <p>Business date</p>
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
         * <p>The remark of the partition column recorded in the physical table.</p>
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
         * <p>Applicable only to time partitions. Valid values:</p>
         * <ul>
         * <li>1: Daily partition.</li>
         * <li>2: Hourly partition.</li>
         * <li>3: Minute partition.</li>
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

        public static ListDerivedIndexResponseBodyDataDataPartitions build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataPartitions self = new ListDerivedIndexResponseBodyDataDataPartitions();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionCn(String partitionCn) {
            this.partitionCn = partitionCn;
            return this;
        }
        public String getPartitionCn() {
            return this.partitionCn;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionColumnDataType(String partitionColumnDataType) {
            this.partitionColumnDataType = partitionColumnDataType;
            return this;
        }
        public String getPartitionColumnDataType() {
            return this.partitionColumnDataType;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionColumnDesc(String partitionColumnDesc) {
            this.partitionColumnDesc = partitionColumnDesc;
            return this;
        }
        public String getPartitionColumnDesc() {
            return this.partitionColumnDesc;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionColumnName(String partitionColumnName) {
            this.partitionColumnName = partitionColumnName;
            return this;
        }
        public String getPartitionColumnName() {
            return this.partitionColumnName;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionDataType(String partitionDataType) {
            this.partitionDataType = partitionDataType;
            return this;
        }
        public String getPartitionDataType() {
            return this.partitionDataType;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionFormat(String partitionFormat) {
            this.partitionFormat = partitionFormat;
            return this;
        }
        public String getPartitionFormat() {
            return this.partitionFormat;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionName(String partitionName) {
            this.partitionName = partitionName;
            return this;
        }
        public String getPartitionName() {
            return this.partitionName;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public ListDerivedIndexResponseBodyDataDataPartitions setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataPathList extends TeaModel {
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
         * <p>The user identifier of the business owner responsible for the business definition.</p>
         * 
         * <strong>example:</strong>
         * <p>10002</p>
         */
        @NameInMap("BizOwner")
        public String bizOwner;

        /**
         * <p>The Chinese name used to display the statistical path in the user interface. For the corresponding English name, refer to Name.</p>
         * 
         * <strong>example:</strong>
         * <p>支付到客户</p>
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
         * <p>The user identifier of the user who last modified this record.</p>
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
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
         * 
         * <strong>example:</strong>
         * <p>10004</p>
         */
        @NameInMap("OpsOwner")
        public String opsOwner;

        /**
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The development status. Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: Developing.
         * A metric submitted in the development environment must still be published separately to the production environment.</li>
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

        public static ListDerivedIndexResponseBodyDataDataPathList build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataPathList self = new ListDerivedIndexResponseBodyDataDataPathList();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataPathList setAtomIndexId(Long atomIndexId) {
            this.atomIndexId = atomIndexId;
            return this;
        }
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setBizObjectCn(String bizObjectCn) {
            this.bizObjectCn = bizObjectCn;
            return this;
        }
        public String getBizObjectCn() {
            return this.bizObjectCn;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setBizObjectName(String bizObjectName) {
            this.bizObjectName = bizObjectName;
            return this;
        }
        public String getBizObjectName() {
            return this.bizObjectName;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setDerivedIndexId(Long derivedIndexId) {
            this.derivedIndexId = derivedIndexId;
            return this;
        }
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setRoleCn(String roleCn) {
            this.roleCn = roleCn;
            return this;
        }
        public String getRoleCn() {
            return this.roleCn;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setRoleName(String roleName) {
            this.roleName = roleName;
            return this;
        }
        public String getRoleName() {
            return this.roleName;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListDerivedIndexResponseBodyDataDataPathList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataProject extends TeaModel {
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
         * <p>The Chinese name of the business unit, which is used for display purposes. Use BizUnitId for queries.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The identifier of the business unit to which the record belongs. It can be used to limit the scope of list queries.</p>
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
         * <p>The Chinese name of the project, which is used for display in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>开发项目</p>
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
         * <p>The ID of the data source used by the project.</p>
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
         * <p>The description of the project, which records the business meaning or usage instructions. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Development project description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The project environment. A value of DEV indicates a development environment, and a value of PROD indicates a production environment or a basic project.</p>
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
         * <p>The ID of the project to which the derived metric belongs. Pass this value to ProjectId when you call GetDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the current project uses the shared computing project configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsShareComputerProject")
        public Boolean isShareComputerProject;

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
         * <p>Sample user</p>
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
         * <p>The English name of the project. To display the Chinese name, read the Cn field.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project_dev</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The namespace tag used to distinguish the namespace used by the project.</p>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("NameSpaceTag")
        public String nameSpaceTag;

        /**
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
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
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static ListDerivedIndexResponseBodyDataDataProject build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataProject self = new ListDerivedIndexResponseBodyDataDataProject();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataProject setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataDataProject setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public ListDerivedIndexResponseBodyDataDataProject setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public ListDerivedIndexResponseBodyDataDataProject setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataDataProject setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataDataProject setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setDataSourceId(Long dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public Long getDataSourceId() {
            return this.dataSourceId;
        }

        public ListDerivedIndexResponseBodyDataDataProject setDataSourceName(String dataSourceName) {
            this.dataSourceName = dataSourceName;
            return this;
        }
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataDataProject setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public ListDerivedIndexResponseBodyDataDataProject setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataDataProject setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataDataProject setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataDataProject setIsShareComputerProject(Boolean isShareComputerProject) {
            this.isShareComputerProject = isShareComputerProject;
            return this;
        }
        public Boolean getIsShareComputerProject() {
            return this.isShareComputerProject;
        }

        public ListDerivedIndexResponseBodyDataDataProject setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataDataProject setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setModeEnum(String modeEnum) {
            this.modeEnum = modeEnum;
            return this;
        }
        public String getModeEnum() {
            return this.modeEnum;
        }

        public ListDerivedIndexResponseBodyDataDataProject setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataDataProject setNameSpaceTag(String nameSpaceTag) {
            this.nameSpaceTag = nameSpaceTag;
            return this;
        }
        public String getNameSpaceTag() {
            return this.nameSpaceTag;
        }

        public ListDerivedIndexResponseBodyDataDataProject setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataDataProject setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataDataProject setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListDerivedIndexResponseBodyDataDataProject setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListDerivedIndexResponseBodyDataDataStatPeriod extends TeaModel {
        /**
         * <p>The abbreviation used to identify the statistical window, such as 1d for the last day. Use the period ID for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>1d</p>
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
         * <p>The Chinese name of the statistical period, which is used for display in the console. For the English name, see Name.</p>
         * 
         * <strong>example:</strong>
         * <p>最近1天</p>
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
         * <p>The business meaning or usage instructions of the statistical period. This field can be empty if not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of the last 1 day</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The end time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. To use an expression, see PeriodEnd.</p>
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
         * <p>The identifier of the statistical period. When you filter by statistical period, convert this value to a string and add it to the StatPeriod array.</p>
         * 
         * <strong>example:</strong>
         * <p>120023</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>Specifies whether a period expression is configured. If the value is true, view the calculation expression of the time window by using PeriodStart and PeriodEnd.</p>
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
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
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
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The calculation period type. Valid values:</p>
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
         * <p>The start time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. To use an expression, see PeriodStart.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 00:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The identifier of the tenant to which this record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static ListDerivedIndexResponseBodyDataDataStatPeriod build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataDataStatPeriod self = new ListDerivedIndexResponseBodyDataDataStatPeriod();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setPeriodEnd(String periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setPeriodStart(String periodStart) {
            this.periodStart = periodStart;
            return this;
        }
        public String getPeriodStart() {
            return this.periodStart;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListDerivedIndexResponseBodyDataDataStatPeriod setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListDerivedIndexResponseBodyDataData extends TeaModel {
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
         * <p>The catalog information of the metric. When filtering by catalog, convert the Id to a string and populate the DerivedIndexFilterCriteria.IndexCatalog array.</p>
         */
        @NameInMap("CatalogDTOS")
        public java.util.List<ListDerivedIndexResponseBodyDataDataCatalogDTOS> catalogDTOS;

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
         * <p>The compute type. Valid values: 1: Automatic encoding. 2: Expert encoding. 3: External table registration. 4: Dedicated for derived metrics. The registration type may be returned when querying history records.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComputeType")
        public Integer computeType;

        /**
         * <p>Indicates whether the metric is materialized. If the value is true, the metric is materialized as a field. To check whether a corresponding version exists in the production environment, refer to HasProd.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConstructionFlag")
        public Boolean constructionFlag;

        /**
         * <p>The data domain information, including the current level identifier, name, and parent data domain identifier. It can be used to locate the business ownership.</p>
         */
        @NameInMap("DataDomain")
        public ListDerivedIndexResponseBodyDataDataDataDomain dataDomain;

        /**
         * <p>The ID of the data domain to which the item belongs. This is used separately from the business segment ID.</p>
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
         * <p>The data type of the calculation result, such as BIGINT, DOUBLE, or STRING. The specific type is determined by the metric definition and the computing engine.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The description of the derived metric, which records its business meaning or usage instructions. This field can be left empty.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of payment count in the last day</p>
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
         * <p>The Chinese name of the statistical granularity, which describes the business granularity represented by each aggregated result.</p>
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
         * <p>Indicates whether a production version exists. A value of true indicates that a corresponding record exists in the production environment. This does not necessarily mean that the latest modification has been published.</p>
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
         * <p>Sample user</p>
         */
        @NameInMap("LastModifierName")
        public String lastModifierName;

        /**
         * <p>The data retention period, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("LifeCycle")
        public Integer lifeCycle;

        /**
         * <p>Derived from the calculation definition of the metric. During automatic coding, it is interpreted in combination with the parent atomic metric, business condition, granularity, and statistical period.</p>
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
         * <p>The English name of the derived metric. Read the Cn field to display the Chinese name.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0ad</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>0: Generated based on naming conventions.</li>
         * <li>1: Custom name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NamingMethod")
        public Integer namingMethod;

        /**
         * <p>A value of true indicates that the current change still needs to be published. For dual-environment projects, production publishing must be completed separately after a successful submission.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedPublish")
        public Boolean needPublish;

        /**
         * <p>The user identifier of the O&amp;M owner responsible for daily operations and maintenance.</p>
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
         * <p>The user identifier of the current owner. This may differ from the creator after personnel changes.</p>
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
         * <p>The parent atomic metric and its associated business conditions and dimension paths. If multiple parent items exist, also check ParentAtomicIndexes.</p>
         */
        @NameInMap("ParentAtomicIndex")
        public ListDerivedIndexResponseBodyDataDataParentAtomicIndex parentAtomicIndex;

        /**
         * <p>Multiple parent atomic metrics and their respective associated business conditions and dimension paths. Read them separately by parent item to avoid mixing business conditions from different sources.</p>
         */
        @NameInMap("ParentAtomicIndexes")
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexes> parentAtomicIndexes;

        /**
         * <p>The logical partitions and their physical column mapping information. You can verify the partition format and whether the corresponding columns exist.</p>
         */
        @NameInMap("Partitions")
        public java.util.List<ListDerivedIndexResponseBodyDataDataPartitions> partitions;

        /**
         * <p>The configured statistical paths and dimension roles used to view how metrics are associated with statistical granularities. Call GetDerivedIndexOptions to retrieve available paths before creation.</p>
         */
        @NameInMap("PathList")
        public java.util.List<ListDerivedIndexResponseBodyDataDataPathList> pathList;

        /**
         * <p>The calculation period type. Valid values:</p>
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
         * <p>This field may be returned for externally registered metrics. The name of the physical table in the catalog. For the specific table identifier, refer to PhysicalTableGuid.</p>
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
         * <p>This field may be returned for externally registered metrics. Indicates the update frequency of the associated physical table.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PhysicalTableUpdateFrequency")
        public String physicalTableUpdateFrequency;

        /**
         * <p>The project to which the derived metric belongs. When querying details, use the Id here as ProjectId and ensure the query environment remains consistent.</p>
         */
        @NameInMap("Project")
        public ListDerivedIndexResponseBodyDataDataProject project;

        /**
         * <p>The servitization status. Valid values:</p>
         * <ul>
         * <li>0: Not servitized.</li>
         * <li>1: Servitization succeeded.</li>
         * <li>2: Servitization failed.
         * This status is independent of the development submit status.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ServitizationStatus")
        public Integer servitizationStatus;

        /**
         * <p>The mapping of source metrics referenced for calculation. Read the associated string value by key. This field may be empty if no mapping is recorded.</p>
         */
        @NameInMap("SourceMetrics")
        public java.util.Map<String, String> sourceMetrics;

        /**
         * <p>The statistical period used by the metric, including the period ID, window boundaries, and period type.</p>
         */
        @NameInMap("StatPeriod")
        public ListDerivedIndexResponseBodyDataDataStatPeriod statPeriod;

        /**
         * <p>The development status. Valid values:</p>
         * <ul>
         * <li>0: Draft.</li>
         * <li>1: Submitting.</li>
         * <li>2: Submitted.</li>
         * <li>100: Developing.
         * A metric submitted in the development environment must still be published separately to the production environment.</li>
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
         * <p>The identifier of the measurement unit configured for the metric. This field may be empty if no unit is configured.</p>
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
         * <p>The identifier of the aggregate table for the business unit to which the metric belongs. You can verify this value against the table IDs in the aggregate table list of the same business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("UnitSummaryId")
        public Long unitSummaryId;

        /**
         * <p>The name of the aggregate logical table for the business unit where the metric resides. You can use this name to identify the associated aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_c21c3ac0aon</p>
         */
        @NameInMap("UnitSummaryName")
        public String unitSummaryName;

        /**
         * <p>The default value for the current modeling creation process is 0. For the specific unit, see UnitId and UnitName.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnitType")
        public Long unitType;

        public static ListDerivedIndexResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyDataData self = new ListDerivedIndexResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyDataData setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public ListDerivedIndexResponseBodyDataData setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public ListDerivedIndexResponseBodyDataData setCatalogDTOS(java.util.List<ListDerivedIndexResponseBodyDataDataCatalogDTOS> catalogDTOS) {
            this.catalogDTOS = catalogDTOS;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataCatalogDTOS> getCatalogDTOS() {
            return this.catalogDTOS;
        }

        public ListDerivedIndexResponseBodyDataData setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public ListDerivedIndexResponseBodyDataData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListDerivedIndexResponseBodyDataData setComputeType(Integer computeType) {
            this.computeType = computeType;
            return this;
        }
        public Integer getComputeType() {
            return this.computeType;
        }

        public ListDerivedIndexResponseBodyDataData setConstructionFlag(Boolean constructionFlag) {
            this.constructionFlag = constructionFlag;
            return this;
        }
        public Boolean getConstructionFlag() {
            return this.constructionFlag;
        }

        public ListDerivedIndexResponseBodyDataData setDataDomain(ListDerivedIndexResponseBodyDataDataDataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public ListDerivedIndexResponseBodyDataDataDataDomain getDataDomain() {
            return this.dataDomain;
        }

        public ListDerivedIndexResponseBodyDataData setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public ListDerivedIndexResponseBodyDataData setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public ListDerivedIndexResponseBodyDataData setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public ListDerivedIndexResponseBodyDataData setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public ListDerivedIndexResponseBodyDataData setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public ListDerivedIndexResponseBodyDataData setDimIds(java.util.List<Long> dimIds) {
            this.dimIds = dimIds;
            return this;
        }
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        public ListDerivedIndexResponseBodyDataData setDispatchFrequency(Integer dispatchFrequency) {
            this.dispatchFrequency = dispatchFrequency;
            return this;
        }
        public Integer getDispatchFrequency() {
            return this.dispatchFrequency;
        }

        public ListDerivedIndexResponseBodyDataData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public ListDerivedIndexResponseBodyDataData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListDerivedIndexResponseBodyDataData setFileOwnerName(String fileOwnerName) {
            this.fileOwnerName = fileOwnerName;
            return this;
        }
        public String getFileOwnerName() {
            return this.fileOwnerName;
        }

        public ListDerivedIndexResponseBodyDataData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDerivedIndexResponseBodyDataData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListDerivedIndexResponseBodyDataData setGranularityCn(String granularityCn) {
            this.granularityCn = granularityCn;
            return this;
        }
        public String getGranularityCn() {
            return this.granularityCn;
        }

        public ListDerivedIndexResponseBodyDataData setGranularityId(Long granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public Long getGranularityId() {
            return this.granularityId;
        }

        public ListDerivedIndexResponseBodyDataData setHasProd(Boolean hasProd) {
            this.hasProd = hasProd;
            return this;
        }
        public Boolean getHasProd() {
            return this.hasProd;
        }

        public ListDerivedIndexResponseBodyDataData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDerivedIndexResponseBodyDataData setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public ListDerivedIndexResponseBodyDataData setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public ListDerivedIndexResponseBodyDataData setLifeCycle(Integer lifeCycle) {
            this.lifeCycle = lifeCycle;
            return this;
        }
        public Integer getLifeCycle() {
            return this.lifeCycle;
        }

        public ListDerivedIndexResponseBodyDataData setLogic(String logic) {
            this.logic = logic;
            return this;
        }
        public String getLogic() {
            return this.logic;
        }

        public ListDerivedIndexResponseBodyDataData setLogicSwitch(Boolean logicSwitch) {
            this.logicSwitch = logicSwitch;
            return this;
        }
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        public ListDerivedIndexResponseBodyDataData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDerivedIndexResponseBodyDataData setNamingMethod(Integer namingMethod) {
            this.namingMethod = namingMethod;
            return this;
        }
        public Integer getNamingMethod() {
            return this.namingMethod;
        }

        public ListDerivedIndexResponseBodyDataData setNeedPublish(Boolean needPublish) {
            this.needPublish = needPublish;
            return this;
        }
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        public ListDerivedIndexResponseBodyDataData setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public ListDerivedIndexResponseBodyDataData setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public ListDerivedIndexResponseBodyDataData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDerivedIndexResponseBodyDataData setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListDerivedIndexResponseBodyDataData setParentAtomicIndex(ListDerivedIndexResponseBodyDataDataParentAtomicIndex parentAtomicIndex) {
            this.parentAtomicIndex = parentAtomicIndex;
            return this;
        }
        public ListDerivedIndexResponseBodyDataDataParentAtomicIndex getParentAtomicIndex() {
            return this.parentAtomicIndex;
        }

        public ListDerivedIndexResponseBodyDataData setParentAtomicIndexes(java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexes> parentAtomicIndexes) {
            this.parentAtomicIndexes = parentAtomicIndexes;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataParentAtomicIndexes> getParentAtomicIndexes() {
            return this.parentAtomicIndexes;
        }

        public ListDerivedIndexResponseBodyDataData setPartitions(java.util.List<ListDerivedIndexResponseBodyDataDataPartitions> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataPartitions> getPartitions() {
            return this.partitions;
        }

        public ListDerivedIndexResponseBodyDataData setPathList(java.util.List<ListDerivedIndexResponseBodyDataDataPathList> pathList) {
            this.pathList = pathList;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataDataPathList> getPathList() {
            return this.pathList;
        }

        public ListDerivedIndexResponseBodyDataData setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalCatalogTableName(String physicalCatalogTableName) {
            this.physicalCatalogTableName = physicalCatalogTableName;
            return this;
        }
        public String getPhysicalCatalogTableName() {
            return this.physicalCatalogTableName;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalColumnDataType(String physicalColumnDataType) {
            this.physicalColumnDataType = physicalColumnDataType;
            return this;
        }
        public String getPhysicalColumnDataType() {
            return this.physicalColumnDataType;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalColumnDesc(String physicalColumnDesc) {
            this.physicalColumnDesc = physicalColumnDesc;
            return this;
        }
        public String getPhysicalColumnDesc() {
            return this.physicalColumnDesc;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalColumnName(String physicalColumnName) {
            this.physicalColumnName = physicalColumnName;
            return this;
        }
        public String getPhysicalColumnName() {
            return this.physicalColumnName;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableDesc(String physicalTableDesc) {
            this.physicalTableDesc = physicalTableDesc;
            return this;
        }
        public String getPhysicalTableDesc() {
            return this.physicalTableDesc;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableExist(Boolean physicalTableExist) {
            this.physicalTableExist = physicalTableExist;
            return this;
        }
        public Boolean getPhysicalTableExist() {
            return this.physicalTableExist;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableGuid(String physicalTableGuid) {
            this.physicalTableGuid = physicalTableGuid;
            return this;
        }
        public String getPhysicalTableGuid() {
            return this.physicalTableGuid;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableLifeCycle(Integer physicalTableLifeCycle) {
            this.physicalTableLifeCycle = physicalTableLifeCycle;
            return this;
        }
        public Integer getPhysicalTableLifeCycle() {
            return this.physicalTableLifeCycle;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableName(String physicalTableName) {
            this.physicalTableName = physicalTableName;
            return this;
        }
        public String getPhysicalTableName() {
            return this.physicalTableName;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableNodeId(String physicalTableNodeId) {
            this.physicalTableNodeId = physicalTableNodeId;
            return this;
        }
        public String getPhysicalTableNodeId() {
            return this.physicalTableNodeId;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableOwnerName(String physicalTableOwnerName) {
            this.physicalTableOwnerName = physicalTableOwnerName;
            return this;
        }
        public String getPhysicalTableOwnerName() {
            return this.physicalTableOwnerName;
        }

        public ListDerivedIndexResponseBodyDataData setPhysicalTableUpdateFrequency(String physicalTableUpdateFrequency) {
            this.physicalTableUpdateFrequency = physicalTableUpdateFrequency;
            return this;
        }
        public String getPhysicalTableUpdateFrequency() {
            return this.physicalTableUpdateFrequency;
        }

        public ListDerivedIndexResponseBodyDataData setProject(ListDerivedIndexResponseBodyDataDataProject project) {
            this.project = project;
            return this;
        }
        public ListDerivedIndexResponseBodyDataDataProject getProject() {
            return this.project;
        }

        public ListDerivedIndexResponseBodyDataData setServitizationStatus(Integer servitizationStatus) {
            this.servitizationStatus = servitizationStatus;
            return this;
        }
        public Integer getServitizationStatus() {
            return this.servitizationStatus;
        }

        public ListDerivedIndexResponseBodyDataData setSourceMetrics(java.util.Map<String, String> sourceMetrics) {
            this.sourceMetrics = sourceMetrics;
            return this;
        }
        public java.util.Map<String, String> getSourceMetrics() {
            return this.sourceMetrics;
        }

        public ListDerivedIndexResponseBodyDataData setStatPeriod(ListDerivedIndexResponseBodyDataDataStatPeriod statPeriod) {
            this.statPeriod = statPeriod;
            return this;
        }
        public ListDerivedIndexResponseBodyDataDataStatPeriod getStatPeriod() {
            return this.statPeriod;
        }

        public ListDerivedIndexResponseBodyDataData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public ListDerivedIndexResponseBodyDataData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public ListDerivedIndexResponseBodyDataData setUnitId(Long unitId) {
            this.unitId = unitId;
            return this;
        }
        public Long getUnitId() {
            return this.unitId;
        }

        public ListDerivedIndexResponseBodyDataData setUnitName(String unitName) {
            this.unitName = unitName;
            return this;
        }
        public String getUnitName() {
            return this.unitName;
        }

        public ListDerivedIndexResponseBodyDataData setUnitSummaryId(Long unitSummaryId) {
            this.unitSummaryId = unitSummaryId;
            return this;
        }
        public Long getUnitSummaryId() {
            return this.unitSummaryId;
        }

        public ListDerivedIndexResponseBodyDataData setUnitSummaryName(String unitSummaryName) {
            this.unitSummaryName = unitSummaryName;
            return this;
        }
        public String getUnitSummaryName() {
            return this.unitSummaryName;
        }

        public ListDerivedIndexResponseBodyDataData setUnitType(Long unitType) {
            this.unitType = unitType;
            return this;
        }
        public Long getUnitType() {
            return this.unitType;
        }

    }

    public static class ListDerivedIndexResponseBodyData extends TeaModel {
        /**
         * <p>The derived metric records on the current page. The Id of each item can be used to query details. The last page may contain fewer records than the PageSize.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListDerivedIndexResponseBodyDataData> data;

        /**
         * <p>The total number of records that meet the specified conditions. If DoNotCount is set to true, do not use this value to determine the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListDerivedIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDerivedIndexResponseBodyData self = new ListDerivedIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDerivedIndexResponseBodyData setData(java.util.List<ListDerivedIndexResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListDerivedIndexResponseBodyDataData> getData() {
            return this.data;
        }

        public ListDerivedIndexResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
