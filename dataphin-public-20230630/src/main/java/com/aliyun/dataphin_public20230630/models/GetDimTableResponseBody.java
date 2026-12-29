// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDimTableResponseBody extends TeaModel {
    /**
     * <p>The error code. OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The dimension table details.</p>
     */
    @NameInMap("Data")
    public GetDimTableResponseBodyData data;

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

    public static GetDimTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDimTableResponseBody self = new GetDimTableResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDimTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetDimTableResponseBody setData(GetDimTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDimTableResponseBodyData getData() {
        return this.data;
    }

    public GetDimTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetDimTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetDimTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDimTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetDimTableResponseBodyDataAttributeListDimRelationDTOList extends TeaModel {
        /**
         * <p>The default value for the association.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("AttributeDefaultValue")
        public String attributeDefaultValue;

        /**
         * <p>The ID of the logical attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The ID of the associated dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>Indicates whether a dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HaveDenepency")
        public Boolean haveDenepency;

        /**
         * <p>The ID of the referenced business object.</p>
         * 
         * <strong>example:</strong>
         * <p>103</p>
         */
        @NameInMap("RefBizObjectId")
        public Long refBizObjectId;

        /**
         * <p>The ID of the referenced dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>The associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RefDimRole")
        public String refDimRole;

        /**
         * <p>The Chinese name of the associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("RefDimRoleCn")
        public String refDimRoleCn;

        /**
         * <p>The mapping method for the dimension partition.</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("RefDimensionPartitionMappingType")
        public String refDimensionPartitionMappingType;

        /**
         * <p>The handling method for unmatched associations.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RelationType")
        public Integer relationType;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataAttributeListDimRelationDTOList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataAttributeListDimRelationDTOList self = new GetDimTableResponseBodyDataAttributeListDimRelationDTOList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setAttributeDefaultValue(String attributeDefaultValue) {
            this.attributeDefaultValue = attributeDefaultValue;
            return this;
        }
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setHaveDenepency(Boolean haveDenepency) {
            this.haveDenepency = haveDenepency;
            return this;
        }
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRefBizObjectId(Long refBizObjectId) {
            this.refBizObjectId = refBizObjectId;
            return this;
        }
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRefDimRole(String refDimRole) {
            this.refDimRole = refDimRole;
            return this;
        }
        public String getRefDimRole() {
            return this.refDimRole;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRefDimRoleCn(String refDimRoleCn) {
            this.refDimRoleCn = refDimRoleCn;
            return this;
        }
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRefDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
            this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
            return this;
        }
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setRelationType(Integer relationType) {
            this.relationType = relationType;
            return this;
        }
        public Integer getRelationType() {
            return this.relationType;
        }

        public GetDimTableResponseBodyDataAttributeListDimRelationDTOList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataAttributeList extends TeaModel {
        /**
         * <p>The data type of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("AttributeDataType")
        public String attributeDataType;

        /**
         * <p>Indicates whether the field is a partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AttributeIsPartition")
        public Boolean attributeIsPartition;

        /**
         * <p>The calculation logic of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>src.id</p>
         */
        @NameInMap("AttributeLogic")
        public String attributeLogic;

        /**
         * <p>The scope of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AttributeScope")
        public String attributeScope;

        /**
         * <p>The order of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeSeq")
        public Integer attributeSeq;

        /**
         * <p>The code of the attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeType")
        public Integer attributeType;

        /**
         * <p>The ID of the business owner.</p>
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
         * <p>The ID of the business process to which the event belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>The Chinese name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>客户编号</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the data owner.</p>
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
         * <p>The description of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer ID description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension association information for the field.</p>
         */
        @NameInMap("DimRelationDTOList")
        public java.util.List<GetDimTableResponseBodyDataAttributeListDimRelationDTOList> dimRelationDTOList;

        /**
         * <p>The ID of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimensionId")
        public Long dimensionId;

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
         * <p>Indicates whether a downstream dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasChildDependence")
        public Boolean hasChildDependence;

        /**
         * <p>Indicates whether online attributes exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasOnline")
        public Boolean hasOnline;

        /**
         * <p>The popularity of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("HotVal")
        public Float hotVal;

        /**
         * <p>The ID of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Indicates whether the field is a foreign key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsFk")
        public Boolean isFk;

        /**
         * <p>Indicates whether the field has a not null constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsNotNull")
        public Boolean isNotNull;

        /**
         * <p>Indicates whether the field is a physical field.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPhysical")
        public Boolean isPhysical;

        /**
         * <p>Indicates whether the field is a primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPk")
        public Boolean isPk;

        /**
         * <p>Indicates whether the field is duplicated with the parent dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsRepeat")
        public Boolean isRepeat;

        /**
         * <p>Indicates whether the field has a unique constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsUnique")
        public Boolean isUnique;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The ID of the model to which the field belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the O&amp;M owner.</p>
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
         * <p>The ID of the owner.</p>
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
         * <p>The sequence of the partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionSeq")
        public Integer partitionSeq;

        /**
         * <p>The type of the time partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionType")
        public Integer partitionType;

        /**
         * <p>Indicates whether the field is a recommended field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Recommend")
        public Boolean recommend;

        /**
         * <p>The remark of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Associated by customer code</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The validation status of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The name of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>s_res_geo</p>
         */
        @NameInMap("Table")
        public String table;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type code of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetDimTableResponseBodyDataAttributeList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataAttributeList self = new GetDimTableResponseBodyDataAttributeList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeDataType(String attributeDataType) {
            this.attributeDataType = attributeDataType;
            return this;
        }
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeIsPartition(Boolean attributeIsPartition) {
            this.attributeIsPartition = attributeIsPartition;
            return this;
        }
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeLogic(String attributeLogic) {
            this.attributeLogic = attributeLogic;
            return this;
        }
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeScope(String attributeScope) {
            this.attributeScope = attributeScope;
            return this;
        }
        public String getAttributeScope() {
            return this.attributeScope;
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeSeq(Integer attributeSeq) {
            this.attributeSeq = attributeSeq;
            return this;
        }
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        public GetDimTableResponseBodyDataAttributeList setAttributeType(Integer attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public Integer getAttributeType() {
            return this.attributeType;
        }

        public GetDimTableResponseBodyDataAttributeList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDimTableResponseBodyDataAttributeList setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDimTableResponseBodyDataAttributeList setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public GetDimTableResponseBodyDataAttributeList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataAttributeList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDimTableResponseBodyDataAttributeList setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDimTableResponseBodyDataAttributeList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataAttributeList setDimRelationDTOList(java.util.List<GetDimTableResponseBodyDataAttributeListDimRelationDTOList> dimRelationDTOList) {
            this.dimRelationDTOList = dimRelationDTOList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataAttributeListDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        public GetDimTableResponseBodyDataAttributeList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDimTableResponseBodyDataAttributeList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataAttributeList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataAttributeList setHasChildDependence(Boolean hasChildDependence) {
            this.hasChildDependence = hasChildDependence;
            return this;
        }
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        public GetDimTableResponseBodyDataAttributeList setHasOnline(Boolean hasOnline) {
            this.hasOnline = hasOnline;
            return this;
        }
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        public GetDimTableResponseBodyDataAttributeList setHotVal(Float hotVal) {
            this.hotVal = hotVal;
            return this;
        }
        public Float getHotVal() {
            return this.hotVal;
        }

        public GetDimTableResponseBodyDataAttributeList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataAttributeList setIsFk(Boolean isFk) {
            this.isFk = isFk;
            return this;
        }
        public Boolean getIsFk() {
            return this.isFk;
        }

        public GetDimTableResponseBodyDataAttributeList setIsNotNull(Boolean isNotNull) {
            this.isNotNull = isNotNull;
            return this;
        }
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        public GetDimTableResponseBodyDataAttributeList setIsPhysical(Boolean isPhysical) {
            this.isPhysical = isPhysical;
            return this;
        }
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        public GetDimTableResponseBodyDataAttributeList setIsPk(Boolean isPk) {
            this.isPk = isPk;
            return this;
        }
        public Boolean getIsPk() {
            return this.isPk;
        }

        public GetDimTableResponseBodyDataAttributeList setIsRepeat(Boolean isRepeat) {
            this.isRepeat = isRepeat;
            return this;
        }
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        public GetDimTableResponseBodyDataAttributeList setIsUnique(Boolean isUnique) {
            this.isUnique = isUnique;
            return this;
        }
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        public GetDimTableResponseBodyDataAttributeList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataAttributeList setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataAttributeList setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDimTableResponseBodyDataAttributeList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataAttributeList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDimTableResponseBodyDataAttributeList setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDimTableResponseBodyDataAttributeList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataAttributeList setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataAttributeList setPartitionSeq(Integer partitionSeq) {
            this.partitionSeq = partitionSeq;
            return this;
        }
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        public GetDimTableResponseBodyDataAttributeList setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetDimTableResponseBodyDataAttributeList setRecommend(Boolean recommend) {
            this.recommend = recommend;
            return this;
        }
        public Boolean getRecommend() {
            return this.recommend;
        }

        public GetDimTableResponseBodyDataAttributeList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetDimTableResponseBodyDataAttributeList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDimTableResponseBodyDataAttributeList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetDimTableResponseBodyDataAttributeList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDimTableResponseBodyDataAttributeList setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList extends TeaModel {
        /**
         * <p>The default value for the association.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("AttributeDefaultValue")
        public String attributeDefaultValue;

        /**
         * <p>The ID of the logical attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The ID of the associated dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>Indicates whether a dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HaveDenepency")
        public Boolean haveDenepency;

        /**
         * <p>The ID of the referenced business object.</p>
         * 
         * <strong>example:</strong>
         * <p>103</p>
         */
        @NameInMap("RefBizObjectId")
        public Long refBizObjectId;

        /**
         * <p>The ID of the referenced dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>The associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RefDimRole")
        public String refDimRole;

        /**
         * <p>The Chinese name of the associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("RefDimRoleCn")
        public String refDimRoleCn;

        /**
         * <p>The mapping method for the dimension partition.</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("RefDimensionPartitionMappingType")
        public String refDimensionPartitionMappingType;

        /**
         * <p>The handling method for unmatched associations.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RelationType")
        public Integer relationType;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList self = new GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setAttributeDefaultValue(String attributeDefaultValue) {
            this.attributeDefaultValue = attributeDefaultValue;
            return this;
        }
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setHaveDenepency(Boolean haveDenepency) {
            this.haveDenepency = haveDenepency;
            return this;
        }
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRefBizObjectId(Long refBizObjectId) {
            this.refBizObjectId = refBizObjectId;
            return this;
        }
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRefDimRole(String refDimRole) {
            this.refDimRole = refDimRole;
            return this;
        }
        public String getRefDimRole() {
            return this.refDimRole;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRefDimRoleCn(String refDimRoleCn) {
            this.refDimRoleCn = refDimRoleCn;
            return this;
        }
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRefDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
            this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
            return this;
        }
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setRelationType(Integer relationType) {
            this.relationType = relationType;
            return this;
        }
        public Integer getRelationType() {
            return this.relationType;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataChildDimsAttributeList extends TeaModel {
        /**
         * <p>The data type of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("AttributeDataType")
        public String attributeDataType;

        /**
         * <p>Indicates whether the field is a partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AttributeIsPartition")
        public Boolean attributeIsPartition;

        /**
         * <p>The calculation logic of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>src.id</p>
         */
        @NameInMap("AttributeLogic")
        public String attributeLogic;

        /**
         * <p>The scope of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AttributeScope")
        public String attributeScope;

        /**
         * <p>The order of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeSeq")
        public Integer attributeSeq;

        /**
         * <p>The code of the attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeType")
        public Integer attributeType;

        /**
         * <p>The ID of the business owner.</p>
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
         * <p>The ID of the business process to which the event belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>The Chinese name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>客户编号</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the data owner.</p>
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
         * <p>The description of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer ID description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension relation information for the child dimension field.</p>
         */
        @NameInMap("DimRelationDTOList")
        public java.util.List<GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList> dimRelationDTOList;

        /**
         * <p>The ID of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimensionId")
        public Long dimensionId;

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
         * <p>Indicates whether a downstream dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasChildDependence")
        public Boolean hasChildDependence;

        /**
         * <p>Indicates whether online attributes exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasOnline")
        public Boolean hasOnline;

        /**
         * <p>The popularity of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("HotVal")
        public Float hotVal;

        /**
         * <p>The ID of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Indicates whether the field is a foreign key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsFk")
        public Boolean isFk;

        /**
         * <p>Indicates whether the field has a not null constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsNotNull")
        public Boolean isNotNull;

        /**
         * <p>Indicates whether the field is a physical field.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPhysical")
        public Boolean isPhysical;

        /**
         * <p>Indicates whether the field is a primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPk")
        public Boolean isPk;

        /**
         * <p>Indicates whether the field is duplicated with the parent dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsRepeat")
        public Boolean isRepeat;

        /**
         * <p>Indicates whether the field has a unique constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsUnique")
        public Boolean isUnique;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The ID of the model to which the field belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the O&amp;M owner.</p>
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
         * <p>The ID of the owner.</p>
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
         * <p>The sequence of the partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionSeq")
        public Integer partitionSeq;

        /**
         * <p>The type of the time partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionType")
        public Integer partitionType;

        /**
         * <p>Indicates whether the field is a recommended field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Recommend")
        public Boolean recommend;

        /**
         * <p>The remark of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Associated by customer code</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The validation status of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The name of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>s_res_geo</p>
         */
        @NameInMap("Table")
        public String table;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type code of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetDimTableResponseBodyDataChildDimsAttributeList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataChildDimsAttributeList self = new GetDimTableResponseBodyDataChildDimsAttributeList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeDataType(String attributeDataType) {
            this.attributeDataType = attributeDataType;
            return this;
        }
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeIsPartition(Boolean attributeIsPartition) {
            this.attributeIsPartition = attributeIsPartition;
            return this;
        }
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeLogic(String attributeLogic) {
            this.attributeLogic = attributeLogic;
            return this;
        }
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeScope(String attributeScope) {
            this.attributeScope = attributeScope;
            return this;
        }
        public String getAttributeScope() {
            return this.attributeScope;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeSeq(Integer attributeSeq) {
            this.attributeSeq = attributeSeq;
            return this;
        }
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setAttributeType(Integer attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public Integer getAttributeType() {
            return this.attributeType;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setDimRelationDTOList(java.util.List<GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList> dimRelationDTOList) {
            this.dimRelationDTOList = dimRelationDTOList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataChildDimsAttributeListDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setHasChildDependence(Boolean hasChildDependence) {
            this.hasChildDependence = hasChildDependence;
            return this;
        }
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setHasOnline(Boolean hasOnline) {
            this.hasOnline = hasOnline;
            return this;
        }
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setHotVal(Float hotVal) {
            this.hotVal = hotVal;
            return this;
        }
        public Float getHotVal() {
            return this.hotVal;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsFk(Boolean isFk) {
            this.isFk = isFk;
            return this;
        }
        public Boolean getIsFk() {
            return this.isFk;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsNotNull(Boolean isNotNull) {
            this.isNotNull = isNotNull;
            return this;
        }
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsPhysical(Boolean isPhysical) {
            this.isPhysical = isPhysical;
            return this;
        }
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsPk(Boolean isPk) {
            this.isPk = isPk;
            return this;
        }
        public Boolean getIsPk() {
            return this.isPk;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsRepeat(Boolean isRepeat) {
            this.isRepeat = isRepeat;
            return this;
        }
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setIsUnique(Boolean isUnique) {
            this.isUnique = isUnique;
            return this;
        }
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setPartitionSeq(Integer partitionSeq) {
            this.partitionSeq = partitionSeq;
            return this;
        }
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setRecommend(Boolean recommend) {
            this.recommend = recommend;
            return this;
        }
        public Boolean getRecommend() {
            return this.recommend;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDimTableResponseBodyDataChildDimsAttributeList setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetDimTableResponseBodyDataChildDims extends TeaModel {
        /**
         * <p>The list of fields in the child dimension.</p>
         */
        @NameInMap("AttributeList")
        public java.util.List<GetDimTableResponseBodyDataChildDimsAttributeList> attributeList;

        /**
         * <p>The Chinese name of the child dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>城市</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the child dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>406</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the child dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_city</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetDimTableResponseBodyDataChildDims build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataChildDims self = new GetDimTableResponseBodyDataChildDims();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataChildDims setAttributeList(java.util.List<GetDimTableResponseBodyDataChildDimsAttributeList> attributeList) {
            this.attributeList = attributeList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataChildDimsAttributeList> getAttributeList() {
            return this.attributeList;
        }

        public GetDimTableResponseBodyDataChildDims setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataChildDims setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDimTableResponseBodyDataChildDims setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetDimTableResponseBodyDataDimDTODataDomain extends TeaModel {
        /**
         * <p>The abbreviation of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>trd</p>
         */
        @NameInMap("Abbreviation")
        public String abbreviation;

        /**
         * <p>The ID of the business owner.</p>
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
         * <p>The ID of the business unit.</p>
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
         * <p>The ID of the data owner.</p>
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
         * <p>The full English name of the data domain.</p>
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
         * <p>The ID of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The English name of the data domain.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the O&amp;M owner.</p>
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
         * <p>The ID of the owner.</p>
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
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataDimDTODataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataDimDTODataDomain self = new GetDimTableResponseBodyDataDimDTODataDomain();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetDimTableResponseBodyDataDimDTODataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataDimDTOEnumDimensionValueList extends TeaModel {
        /**
         * <p>The Chinese name of the enumeration member.</p>
         * 
         * <strong>example:</strong>
         * <p>已支付</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The description of the enumeration member.</p>
         * 
         * <strong>example:</strong>
         * <p>Paid status description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The ID of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimensionId")
        public Long dimensionId;

        /**
         * <p>The description of the enumeration value.</p>
         * 
         * <strong>example:</strong>
         * <p>Paid</p>
         */
        @NameInMap("EnumDesc")
        public String enumDesc;

        /**
         * <p>The enumeration code.</p>
         * 
         * <strong>example:</strong>
         * <p>PAID</p>
         */
        @NameInMap("EnumValue")
        public String enumValue;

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
         * <p>The ID of the enumeration member.</p>
         * 
         * <strong>example:</strong>
         * <p>630</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The English name of the enumeration member.</p>
         * 
         * <strong>example:</strong>
         * <p>paid</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the owner.</p>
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
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataDimDTOEnumDimensionValueList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataDimDTOEnumDimensionValueList self = new GetDimTableResponseBodyDataDimDTOEnumDimensionValueList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setEnumDesc(String enumDesc) {
            this.enumDesc = enumDesc;
            return this;
        }
        public String getEnumDesc() {
            return this.enumDesc;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setEnumValue(String enumValue) {
            this.enumValue = enumValue;
            return this;
        }
        public String getEnumValue() {
            return this.enumValue;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataDimDTOEnumDimensionValueList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataDimDTOLevelConfig extends TeaModel {
        /**
         * <p>The name of the child node field.</p>
         * 
         * <strong>example:</strong>
         * <p>id</p>
         */
        @NameInMap("ChildFieldName")
        public String childFieldName;

        /**
         * <p>The Chinese name of the hierarchy configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Region hierarchy</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The description of the hierarchy configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Region hierarchy description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimensions.</p>
         */
        @NameInMap("DimensionList")
        public java.util.List<Long> dimensionList;

        /**
         * <p>The default value for empty hierarchy levels.</p>
         * 
         * <strong>example:</strong>
         * <p>Uncategorized</p>
         */
        @NameInMap("EmptyLevelDefaultValue")
        public String emptyLevelDefaultValue;

        /**
         * <p>The filter condition for the hierarchy.</p>
         * 
         * <strong>example:</strong>
         * <p>level&gt;0</p>
         */
        @NameInMap("FilterCondition")
        public String filterCondition;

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
         * <p>Specifies whether the hierarchy includes leaf nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasLeaf")
        public Boolean hasLeaf;

        /**
         * <p>The ID of the hierarchy configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>631</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("LastModifier")
        public String lastModifier;

        /**
         * <p>The maximum number of levels.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("MaxLevel")
        public Integer maxLevel;

        /**
         * <p>The name of the intermediate table for the hierarchy.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_geo_mid</p>
         */
        @NameInMap("MidTableName")
        public String midTableName;

        /**
         * <p>The English name of the hierarchy configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>region</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The Chinese name of the naming field.</p>
         * 
         * <strong>example:</strong>
         * <p>Region name</p>
         */
        @NameInMap("NamingFieldCn")
        public String namingFieldCn;

        /**
         * <p>The English name of the naming field.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("NamingFieldName")
        public String namingFieldName;

        /**
         * <p>The ID of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The name of the parent node field.</p>
         * 
         * <strong>example:</strong>
         * <p>parent_id</p>
         */
        @NameInMap("ParentFieldName")
        public String parentFieldName;

        /**
         * <p>The ID of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The English name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The condition for the root node.</p>
         * 
         * <strong>example:</strong>
         * <p>parent_id=0</p>
         */
        @NameInMap("RootCondition")
        public String rootCondition;

        /**
         * <p>The source primary key field.</p>
         * 
         * <strong>example:</strong>
         * <p>id</p>
         */
        @NameInMap("SourcePk")
        public String sourcePk;

        /**
         * <p>The Chinese name of the source primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>Region code</p>
         */
        @NameInMap("SourcePkCn")
        public String sourcePkCn;

        /**
         * <p>The data type of the source primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("SourcePkDataType")
        public String sourcePkDataType;

        /**
         * <p>The source table for the hierarchy.</p>
         * 
         * <strong>example:</strong>
         * <p>s_res_geo</p>
         */
        @NameInMap("SourceTableName")
        public String sourceTableName;

        /**
         * <p>The development status.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataDimDTOLevelConfig build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataDimDTOLevelConfig self = new GetDimTableResponseBodyDataDimDTOLevelConfig();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setChildFieldName(String childFieldName) {
            this.childFieldName = childFieldName;
            return this;
        }
        public String getChildFieldName() {
            return this.childFieldName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setDimensionList(java.util.List<Long> dimensionList) {
            this.dimensionList = dimensionList;
            return this;
        }
        public java.util.List<Long> getDimensionList() {
            return this.dimensionList;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setEmptyLevelDefaultValue(String emptyLevelDefaultValue) {
            this.emptyLevelDefaultValue = emptyLevelDefaultValue;
            return this;
        }
        public String getEmptyLevelDefaultValue() {
            return this.emptyLevelDefaultValue;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setFilterCondition(String filterCondition) {
            this.filterCondition = filterCondition;
            return this;
        }
        public String getFilterCondition() {
            return this.filterCondition;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setHasLeaf(Boolean hasLeaf) {
            this.hasLeaf = hasLeaf;
            return this;
        }
        public Boolean getHasLeaf() {
            return this.hasLeaf;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setMaxLevel(Integer maxLevel) {
            this.maxLevel = maxLevel;
            return this;
        }
        public Integer getMaxLevel() {
            return this.maxLevel;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setMidTableName(String midTableName) {
            this.midTableName = midTableName;
            return this;
        }
        public String getMidTableName() {
            return this.midTableName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setNamingFieldCn(String namingFieldCn) {
            this.namingFieldCn = namingFieldCn;
            return this;
        }
        public String getNamingFieldCn() {
            return this.namingFieldCn;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setNamingFieldName(String namingFieldName) {
            this.namingFieldName = namingFieldName;
            return this;
        }
        public String getNamingFieldName() {
            return this.namingFieldName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setParentFieldName(String parentFieldName) {
            this.parentFieldName = parentFieldName;
            return this;
        }
        public String getParentFieldName() {
            return this.parentFieldName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setRootCondition(String rootCondition) {
            this.rootCondition = rootCondition;
            return this;
        }
        public String getRootCondition() {
            return this.rootCondition;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setSourcePk(String sourcePk) {
            this.sourcePk = sourcePk;
            return this;
        }
        public String getSourcePk() {
            return this.sourcePk;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setSourcePkCn(String sourcePkCn) {
            this.sourcePkCn = sourcePkCn;
            return this;
        }
        public String getSourcePkCn() {
            return this.sourcePkCn;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setSourcePkDataType(String sourcePkDataType) {
            this.sourcePkDataType = sourcePkDataType;
            return this;
        }
        public String getSourcePkDataType() {
            return this.sourcePkDataType;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setSourceTableName(String sourceTableName) {
            this.sourceTableName = sourceTableName;
            return this;
        }
        public String getSourceTableName() {
            return this.sourceTableName;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDimTableResponseBodyDataDimDTOLevelConfig setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataDimDTO extends TeaModel {
        /**
         * <p>Specifies whether version upgrade is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AllowRebuild")
        public Boolean allowRebuild;

        /**
         * <p>The ID of the asset owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("AssetOwnerId")
        public String assetOwnerId;

        /**
         * <p>The name of the asset owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("AssetOwnerName")
        public String assetOwnerName;

        /**
         * <p>The ID of the dimension mapping attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The business object ID.</p>
         * 
         * <strong>example:</strong>
         * <p>103</p>
         */
        @NameInMap("BizObjectId")
        public Long bizObjectId;

        /**
         * <p>The ID of the business owner.</p>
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
         * <p>The Chinese name of the business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The ID of the business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The English name of the business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>trade</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>The list of dimensions.</p>
         */
        @NameInMap("BridgeDimIds")
        public java.util.List<Long> bridgeDimIds;

        /**
         * <p>The Chinese name of the dimension table.</p>
         * 
         * <strong>example:</strong>
         * <p>客户维度</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The type of the mapping column.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("ColumnDataType")
        public String columnDataType;

        /**
         * <p>The calculation method of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("ComputeType")
        public String computeType;

        /**
         * <p>The data domain information.</p>
         */
        @NameInMap("DataDomain")
        public GetDimTableResponseBodyDataDimDTODataDomain dataDomain;

        /**
         * <p>The ID of the data owner.</p>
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
         * <p>The partitioning policy for derived metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>bizdate</p>
         */
        @NameInMap("DerivedIndexPartition")
        public String derivedIndexPartition;

        /**
         * <p>The description of the dimension table.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer dimension description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The archiving logic.</p>
         * 
         * <strong>example:</strong>
         * <p>ds&lt;&quot;20260101&quot;</p>
         */
        @NameInMap("DesignArchiveLogic")
        public String designArchiveLogic;

        /**
         * <p>The design creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("DesignGmtCreate")
        public String designGmtCreate;

        /**
         * <p>The design modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("DesignGmtModified")
        public String designGmtModified;

        /**
         * <p>Specifies whether archiving is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DesignIsArchive")
        public Boolean designIsArchive;

        /**
         * <p>The ID of the last design modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("DesignLastModifier")
        public String designLastModifier;

        /**
         * <p>The design lifecycle.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("DesignLifecycle")
        public Integer designLifecycle;

        /**
         * <p>The ID of the design owner.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("DesignOwner")
        public String designOwner;

        /**
         * <p>The design status.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("DesignStatus")
        public String designStatus;

        /**
         * <p>The development owner ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("DevOwnerId")
        public String devOwnerId;

        /**
         * <p>The name of the development owner.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("DevOwnerName")
        public String devOwnerName;

        /**
         * <p>The description of the dimension column.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer identifier</p>
         */
        @NameInMap("DimColumnDesc")
        public String dimColumnDesc;

        /**
         * <p>The name of the dimension column.</p>
         * 
         * <strong>example:</strong>
         * <p>customer_id</p>
         */
        @NameInMap("DimColumnName")
        public String dimColumnName;

        /**
         * <p>The name of the dimension primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("DimensionPk")
        public String dimensionPk;

        /**
         * <p>The Chinese name of the dimension primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>客户编号</p>
         */
        @NameInMap("DimensionPkCn")
        public String dimensionPkCn;

        /**
         * <p>The data type of the primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DimensionPkDataType")
        public String dimensionPkDataType;

        /**
         * <p>The ID of the primary key attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("DimensionPkId")
        public Long dimensionPkId;

        /**
         * <p>The calculation logic of the primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT src.rpc_id</p>
         */
        @NameInMap("DimensionPkLogic")
        public String dimensionPkLogic;

        /**
         * <p>The source table of the primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>s_res_geo</p>
         */
        @NameInMap("DimensionPkSourceTable")
        public String dimensionPkSourceTable;

        /**
         * <p>The type of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("DimensionType")
        public String dimensionType;

        /**
         * <p>The list of dimension enumeration values.</p>
         */
        @NameInMap("EnumDimensionValueList")
        public java.util.List<GetDimTableResponseBodyDataDimDTOEnumDimensionValueList> enumDimensionValueList;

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
         * <p>Specifies whether a production dimension already exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasProdDimTable")
        public Boolean hasProdDimTable;

        /**
         * <p>The ID of the dimension table.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether it is a composite primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCompositePk")
        public Boolean isCompositePk;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The dimension hierarchy configuration information.</p>
         */
        @NameInMap("LevelConfig")
        public GetDimTableResponseBodyDataDimDTOLevelConfig levelConfig;

        /**
         * <p>The main dimension ID.</p>
         * 
         * <strong>example:</strong>
         * <p>401</p>
         */
        @NameInMap("MainDimId")
        public Long mainDimId;

        /**
         * <p>The English name of the dimension table.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Specifies whether publishing is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedPublish")
        public Boolean needPublish;

        /**
         * <p>The ID of the O&amp;M owner.</p>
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
         * <p>The ID of the owner.</p>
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
         * <p>The parent dimension ID.</p>
         * 
         * <strong>example:</strong>
         * <p>405</p>
         */
        @NameInMap("ParentDimensionId")
        public Long parentDimensionId;

        /**
         * <p>The dimension calculation period.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        /**
         * <p>Specifies whether the physical column exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PhysicalColumnExist")
        public Boolean physicalColumnExist;

        /**
         * <p>The Chinese name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>Transaction development project</p>
         */
        @NameInMap("ProjectCn")
        public String projectCn;

        /**
         * <p>The ID of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The English name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The Chinese name of the metric dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("RoleCnForIndex")
        public String roleCnForIndex;

        /**
         * <p>The metric dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RoleForIndex")
        public String roleForIndex;

        /**
         * <p>The development status.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataDimDTO build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataDimDTO self = new GetDimTableResponseBodyDataDimDTO();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataDimDTO setAllowRebuild(Boolean allowRebuild) {
            this.allowRebuild = allowRebuild;
            return this;
        }
        public Boolean getAllowRebuild() {
            return this.allowRebuild;
        }

        public GetDimTableResponseBodyDataDimDTO setAssetOwnerId(String assetOwnerId) {
            this.assetOwnerId = assetOwnerId;
            return this;
        }
        public String getAssetOwnerId() {
            return this.assetOwnerId;
        }

        public GetDimTableResponseBodyDataDimDTO setAssetOwnerName(String assetOwnerName) {
            this.assetOwnerName = assetOwnerName;
            return this;
        }
        public String getAssetOwnerName() {
            return this.assetOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTO setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDimTableResponseBodyDataDimDTO setBizObjectId(Long bizObjectId) {
            this.bizObjectId = bizObjectId;
            return this;
        }
        public Long getBizObjectId() {
            return this.bizObjectId;
        }

        public GetDimTableResponseBodyDataDimDTO setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDimTableResponseBodyDataDimDTO setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTO setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetDimTableResponseBodyDataDimDTO setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetDimTableResponseBodyDataDimDTO setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public GetDimTableResponseBodyDataDimDTO setBridgeDimIds(java.util.List<Long> bridgeDimIds) {
            this.bridgeDimIds = bridgeDimIds;
            return this;
        }
        public java.util.List<Long> getBridgeDimIds() {
            return this.bridgeDimIds;
        }

        public GetDimTableResponseBodyDataDimDTO setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataDimDTO setColumnDataType(String columnDataType) {
            this.columnDataType = columnDataType;
            return this;
        }
        public String getColumnDataType() {
            return this.columnDataType;
        }

        public GetDimTableResponseBodyDataDimDTO setComputeType(String computeType) {
            this.computeType = computeType;
            return this;
        }
        public String getComputeType() {
            return this.computeType;
        }

        public GetDimTableResponseBodyDataDimDTO setDataDomain(GetDimTableResponseBodyDataDimDTODataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetDimTableResponseBodyDataDimDTODataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetDimTableResponseBodyDataDimDTO setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDimTableResponseBodyDataDimDTO setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTO setDerivedIndexPartition(String derivedIndexPartition) {
            this.derivedIndexPartition = derivedIndexPartition;
            return this;
        }
        public String getDerivedIndexPartition() {
            return this.derivedIndexPartition;
        }

        public GetDimTableResponseBodyDataDimDTO setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignArchiveLogic(String designArchiveLogic) {
            this.designArchiveLogic = designArchiveLogic;
            return this;
        }
        public String getDesignArchiveLogic() {
            return this.designArchiveLogic;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignGmtCreate(String designGmtCreate) {
            this.designGmtCreate = designGmtCreate;
            return this;
        }
        public String getDesignGmtCreate() {
            return this.designGmtCreate;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignGmtModified(String designGmtModified) {
            this.designGmtModified = designGmtModified;
            return this;
        }
        public String getDesignGmtModified() {
            return this.designGmtModified;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignIsArchive(Boolean designIsArchive) {
            this.designIsArchive = designIsArchive;
            return this;
        }
        public Boolean getDesignIsArchive() {
            return this.designIsArchive;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignLastModifier(String designLastModifier) {
            this.designLastModifier = designLastModifier;
            return this;
        }
        public String getDesignLastModifier() {
            return this.designLastModifier;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignLifecycle(Integer designLifecycle) {
            this.designLifecycle = designLifecycle;
            return this;
        }
        public Integer getDesignLifecycle() {
            return this.designLifecycle;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignOwner(String designOwner) {
            this.designOwner = designOwner;
            return this;
        }
        public String getDesignOwner() {
            return this.designOwner;
        }

        public GetDimTableResponseBodyDataDimDTO setDesignStatus(String designStatus) {
            this.designStatus = designStatus;
            return this;
        }
        public String getDesignStatus() {
            return this.designStatus;
        }

        public GetDimTableResponseBodyDataDimDTO setDevOwnerId(String devOwnerId) {
            this.devOwnerId = devOwnerId;
            return this;
        }
        public String getDevOwnerId() {
            return this.devOwnerId;
        }

        public GetDimTableResponseBodyDataDimDTO setDevOwnerName(String devOwnerName) {
            this.devOwnerName = devOwnerName;
            return this;
        }
        public String getDevOwnerName() {
            return this.devOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTO setDimColumnDesc(String dimColumnDesc) {
            this.dimColumnDesc = dimColumnDesc;
            return this;
        }
        public String getDimColumnDesc() {
            return this.dimColumnDesc;
        }

        public GetDimTableResponseBodyDataDimDTO setDimColumnName(String dimColumnName) {
            this.dimColumnName = dimColumnName;
            return this;
        }
        public String getDimColumnName() {
            return this.dimColumnName;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPk(String dimensionPk) {
            this.dimensionPk = dimensionPk;
            return this;
        }
        public String getDimensionPk() {
            return this.dimensionPk;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPkCn(String dimensionPkCn) {
            this.dimensionPkCn = dimensionPkCn;
            return this;
        }
        public String getDimensionPkCn() {
            return this.dimensionPkCn;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPkDataType(String dimensionPkDataType) {
            this.dimensionPkDataType = dimensionPkDataType;
            return this;
        }
        public String getDimensionPkDataType() {
            return this.dimensionPkDataType;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPkId(Long dimensionPkId) {
            this.dimensionPkId = dimensionPkId;
            return this;
        }
        public Long getDimensionPkId() {
            return this.dimensionPkId;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPkLogic(String dimensionPkLogic) {
            this.dimensionPkLogic = dimensionPkLogic;
            return this;
        }
        public String getDimensionPkLogic() {
            return this.dimensionPkLogic;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionPkSourceTable(String dimensionPkSourceTable) {
            this.dimensionPkSourceTable = dimensionPkSourceTable;
            return this;
        }
        public String getDimensionPkSourceTable() {
            return this.dimensionPkSourceTable;
        }

        public GetDimTableResponseBodyDataDimDTO setDimensionType(String dimensionType) {
            this.dimensionType = dimensionType;
            return this;
        }
        public String getDimensionType() {
            return this.dimensionType;
        }

        public GetDimTableResponseBodyDataDimDTO setEnumDimensionValueList(java.util.List<GetDimTableResponseBodyDataDimDTOEnumDimensionValueList> enumDimensionValueList) {
            this.enumDimensionValueList = enumDimensionValueList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataDimDTOEnumDimensionValueList> getEnumDimensionValueList() {
            return this.enumDimensionValueList;
        }

        public GetDimTableResponseBodyDataDimDTO setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataDimDTO setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataDimDTO setHasProdDimTable(Boolean hasProdDimTable) {
            this.hasProdDimTable = hasProdDimTable;
            return this;
        }
        public Boolean getHasProdDimTable() {
            return this.hasProdDimTable;
        }

        public GetDimTableResponseBodyDataDimDTO setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataDimDTO setIsCompositePk(Boolean isCompositePk) {
            this.isCompositePk = isCompositePk;
            return this;
        }
        public Boolean getIsCompositePk() {
            return this.isCompositePk;
        }

        public GetDimTableResponseBodyDataDimDTO setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataDimDTO setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataDimDTO setLevelConfig(GetDimTableResponseBodyDataDimDTOLevelConfig levelConfig) {
            this.levelConfig = levelConfig;
            return this;
        }
        public GetDimTableResponseBodyDataDimDTOLevelConfig getLevelConfig() {
            return this.levelConfig;
        }

        public GetDimTableResponseBodyDataDimDTO setMainDimId(Long mainDimId) {
            this.mainDimId = mainDimId;
            return this;
        }
        public Long getMainDimId() {
            return this.mainDimId;
        }

        public GetDimTableResponseBodyDataDimDTO setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataDimDTO setNeedPublish(Boolean needPublish) {
            this.needPublish = needPublish;
            return this;
        }
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        public GetDimTableResponseBodyDataDimDTO setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDimTableResponseBodyDataDimDTO setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDimTableResponseBodyDataDimDTO setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataDimDTO setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataDimDTO setParentDimensionId(Long parentDimensionId) {
            this.parentDimensionId = parentDimensionId;
            return this;
        }
        public Long getParentDimensionId() {
            return this.parentDimensionId;
        }

        public GetDimTableResponseBodyDataDimDTO setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetDimTableResponseBodyDataDimDTO setPhysicalColumnExist(Boolean physicalColumnExist) {
            this.physicalColumnExist = physicalColumnExist;
            return this;
        }
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        public GetDimTableResponseBodyDataDimDTO setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetDimTableResponseBodyDataDimDTO setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetDimTableResponseBodyDataDimDTO setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetDimTableResponseBodyDataDimDTO setRoleCnForIndex(String roleCnForIndex) {
            this.roleCnForIndex = roleCnForIndex;
            return this;
        }
        public String getRoleCnForIndex() {
            return this.roleCnForIndex;
        }

        public GetDimTableResponseBodyDataDimDTO setRoleForIndex(String roleForIndex) {
            this.roleForIndex = roleForIndex;
            return this;
        }
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

        public GetDimTableResponseBodyDataDimDTO setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDimTableResponseBodyDataDimDTO setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList extends TeaModel {
        /**
         * <p>The default value for the association.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("AttributeDefaultValue")
        public String attributeDefaultValue;

        /**
         * <p>The ID of the logical attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The ID of the associated dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimId")
        public Long dimId;

        /**
         * <p>Indicates whether a dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HaveDenepency")
        public Boolean haveDenepency;

        /**
         * <p>The ID of the referenced business object.</p>
         * 
         * <strong>example:</strong>
         * <p>103</p>
         */
        @NameInMap("RefBizObjectId")
        public Long refBizObjectId;

        /**
         * <p>The ID of the referenced dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>The associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>buyer</p>
         */
        @NameInMap("RefDimRole")
        public String refDimRole;

        /**
         * <p>The Chinese name of the associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>买家</p>
         */
        @NameInMap("RefDimRoleCn")
        public String refDimRoleCn;

        /**
         * <p>The mapping method for the dimension partition.</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("RefDimensionPartitionMappingType")
        public String refDimensionPartitionMappingType;

        /**
         * <p>The handling method for unmatched associations.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RelationType")
        public Integer relationType;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList self = new GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setAttributeDefaultValue(String attributeDefaultValue) {
            this.attributeDefaultValue = attributeDefaultValue;
            return this;
        }
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setHaveDenepency(Boolean haveDenepency) {
            this.haveDenepency = haveDenepency;
            return this;
        }
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRefBizObjectId(Long refBizObjectId) {
            this.refBizObjectId = refBizObjectId;
            return this;
        }
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRefDimRole(String refDimRole) {
            this.refDimRole = refDimRole;
            return this;
        }
        public String getRefDimRole() {
            return this.refDimRole;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRefDimRoleCn(String refDimRoleCn) {
            this.refDimRoleCn = refDimRoleCn;
            return this;
        }
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRefDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
            this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
            return this;
        }
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setRelationType(Integer relationType) {
            this.relationType = relationType;
            return this;
        }
        public Integer getRelationType() {
            return this.relationType;
        }

        public GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetDimTableResponseBodyDataParentDimAttributeList extends TeaModel {
        /**
         * <p>The data type of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("AttributeDataType")
        public String attributeDataType;

        /**
         * <p>Indicates whether the field is a partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AttributeIsPartition")
        public Boolean attributeIsPartition;

        /**
         * <p>The calculation logic of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>src.id</p>
         */
        @NameInMap("AttributeLogic")
        public String attributeLogic;

        /**
         * <p>The scope of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("AttributeScope")
        public String attributeScope;

        /**
         * <p>The order of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeSeq")
        public Integer attributeSeq;

        /**
         * <p>The code of the attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AttributeType")
        public Integer attributeType;

        /**
         * <p>The ID of the business owner.</p>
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
         * <p>The ID of the business process to which the event belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>The Chinese name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>客户编号</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The ID of the data owner.</p>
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
         * <p>The description of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer ID description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension relation information for the parent dimension field.</p>
         */
        @NameInMap("DimRelationDTOList")
        public java.util.List<GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList> dimRelationDTOList;

        /**
         * <p>The ID of the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("DimensionId")
        public Long dimensionId;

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
         * <p>Indicates whether a downstream dependency exists.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasChildDependence")
        public Boolean hasChildDependence;

        /**
         * <p>Indicates whether online attributes exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasOnline")
        public Boolean hasOnline;

        /**
         * <p>The popularity of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("HotVal")
        public Float hotVal;

        /**
         * <p>The ID of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Indicates whether the field is a foreign key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsFk")
        public Boolean isFk;

        /**
         * <p>Indicates whether the field has a not null constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsNotNull")
        public Boolean isNotNull;

        /**
         * <p>Indicates whether the field is a physical field.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPhysical")
        public Boolean isPhysical;

        /**
         * <p>Indicates whether the field is a primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPk")
        public Boolean isPk;

        /**
         * <p>Indicates whether the field is duplicated with the parent dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsRepeat")
        public Boolean isRepeat;

        /**
         * <p>Indicates whether the field has a unique constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsUnique")
        public Boolean isUnique;

        /**
         * <p>The ID of the last modifier.</p>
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
         * <p>The ID of the model to which the field belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the O&amp;M owner.</p>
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
         * <p>The ID of the owner.</p>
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
         * <p>The sequence of the partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionSeq")
        public Integer partitionSeq;

        /**
         * <p>The type of the time partition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionType")
        public Integer partitionType;

        /**
         * <p>Indicates whether the field is a recommended field.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Recommend")
        public Boolean recommend;

        /**
         * <p>The remark of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>Associated by customer code</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The validation status of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The name of the source table.</p>
         * 
         * <strong>example:</strong>
         * <p>s_res_geo</p>
         */
        @NameInMap("Table")
        public String table;

        /**
         * <p>The ID of the tenant to which the item belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type code of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetDimTableResponseBodyDataParentDimAttributeList build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataParentDimAttributeList self = new GetDimTableResponseBodyDataParentDimAttributeList();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeDataType(String attributeDataType) {
            this.attributeDataType = attributeDataType;
            return this;
        }
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeIsPartition(Boolean attributeIsPartition) {
            this.attributeIsPartition = attributeIsPartition;
            return this;
        }
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeLogic(String attributeLogic) {
            this.attributeLogic = attributeLogic;
            return this;
        }
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeScope(String attributeScope) {
            this.attributeScope = attributeScope;
            return this;
        }
        public String getAttributeScope() {
            return this.attributeScope;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeSeq(Integer attributeSeq) {
            this.attributeSeq = attributeSeq;
            return this;
        }
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setAttributeType(Integer attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public Integer getAttributeType() {
            return this.attributeType;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setDimRelationDTOList(java.util.List<GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList> dimRelationDTOList) {
            this.dimRelationDTOList = dimRelationDTOList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataParentDimAttributeListDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setHasChildDependence(Boolean hasChildDependence) {
            this.hasChildDependence = hasChildDependence;
            return this;
        }
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setHasOnline(Boolean hasOnline) {
            this.hasOnline = hasOnline;
            return this;
        }
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setHotVal(Float hotVal) {
            this.hotVal = hotVal;
            return this;
        }
        public Float getHotVal() {
            return this.hotVal;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsFk(Boolean isFk) {
            this.isFk = isFk;
            return this;
        }
        public Boolean getIsFk() {
            return this.isFk;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsNotNull(Boolean isNotNull) {
            this.isNotNull = isNotNull;
            return this;
        }
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsPhysical(Boolean isPhysical) {
            this.isPhysical = isPhysical;
            return this;
        }
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsPk(Boolean isPk) {
            this.isPk = isPk;
            return this;
        }
        public Boolean getIsPk() {
            return this.isPk;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsRepeat(Boolean isRepeat) {
            this.isRepeat = isRepeat;
            return this;
        }
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setIsUnique(Boolean isUnique) {
            this.isUnique = isUnique;
            return this;
        }
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setPartitionSeq(Integer partitionSeq) {
            this.partitionSeq = partitionSeq;
            return this;
        }
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setRecommend(Boolean recommend) {
            this.recommend = recommend;
            return this;
        }
        public Boolean getRecommend() {
            return this.recommend;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetDimTableResponseBodyDataParentDimAttributeList setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetDimTableResponseBodyDataParentDim extends TeaModel {
        /**
         * <p>The list of fields of the parent dimension.</p>
         */
        @NameInMap("AttributeList")
        public java.util.List<GetDimTableResponseBodyDataParentDimAttributeList> attributeList;

        /**
         * <p>The Chinese name of the parent dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>省份</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The parent dimension ID.</p>
         * 
         * <strong>example:</strong>
         * <p>405</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the parent dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_province</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetDimTableResponseBodyDataParentDim build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyDataParentDim self = new GetDimTableResponseBodyDataParentDim();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyDataParentDim setAttributeList(java.util.List<GetDimTableResponseBodyDataParentDimAttributeList> attributeList) {
            this.attributeList = attributeList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataParentDimAttributeList> getAttributeList() {
            return this.attributeList;
        }

        public GetDimTableResponseBodyDataParentDim setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetDimTableResponseBodyDataParentDim setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetDimTableResponseBodyDataParentDim setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetDimTableResponseBodyData extends TeaModel {
        /**
         * <p>The list of fields in the dimension table.</p>
         */
        @NameInMap("AttributeList")
        public java.util.List<GetDimTableResponseBodyDataAttributeList> attributeList;

        /**
         * <p>The list of child dimensions.</p>
         */
        @NameInMap("ChildDims")
        public java.util.List<GetDimTableResponseBodyDataChildDims> childDims;

        /**
         * <p>The basic information about the dimension table.</p>
         */
        @NameInMap("DimDTO")
        public GetDimTableResponseBodyDataDimDTO dimDTO;

        /**
         * <p>The scheduling configuration string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;modelId&quot;:223396,&quot;basicInfo&quot;:{&quot;logicalTableName&quot;:&quot;dim_c21c3ac0an&quot;,&quot;operatorType&quot;:&quot;ONE_SERVICE_SQL&quot;}}</p>
         */
        @NameInMap("LogicalTableScheduleConfigJson")
        public String logicalTableScheduleConfigJson;

        /**
         * <p>The parent dimension information.</p>
         */
        @NameInMap("ParentDim")
        public GetDimTableResponseBodyDataParentDim parentDim;

        public static GetDimTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDimTableResponseBodyData self = new GetDimTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDimTableResponseBodyData setAttributeList(java.util.List<GetDimTableResponseBodyDataAttributeList> attributeList) {
            this.attributeList = attributeList;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataAttributeList> getAttributeList() {
            return this.attributeList;
        }

        public GetDimTableResponseBodyData setChildDims(java.util.List<GetDimTableResponseBodyDataChildDims> childDims) {
            this.childDims = childDims;
            return this;
        }
        public java.util.List<GetDimTableResponseBodyDataChildDims> getChildDims() {
            return this.childDims;
        }

        public GetDimTableResponseBodyData setDimDTO(GetDimTableResponseBodyDataDimDTO dimDTO) {
            this.dimDTO = dimDTO;
            return this;
        }
        public GetDimTableResponseBodyDataDimDTO getDimDTO() {
            return this.dimDTO;
        }

        public GetDimTableResponseBodyData setLogicalTableScheduleConfigJson(String logicalTableScheduleConfigJson) {
            this.logicalTableScheduleConfigJson = logicalTableScheduleConfigJson;
            return this;
        }
        public String getLogicalTableScheduleConfigJson() {
            return this.logicalTableScheduleConfigJson;
        }

        public GetDimTableResponseBodyData setParentDim(GetDimTableResponseBodyDataParentDim parentDim) {
            this.parentDim = parentDim;
            return this;
        }
        public GetDimTableResponseBodyDataParentDim getParentDim() {
            return this.parentDim;
        }

    }

}
