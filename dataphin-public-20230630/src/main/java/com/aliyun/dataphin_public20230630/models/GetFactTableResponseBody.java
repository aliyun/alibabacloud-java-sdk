// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetFactTableResponseBody extends TeaModel {
    /**
     * <p>The error code. OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The query result for the fact table details, including the field list, fact table information, and scheduling configuration.</p>
     */
    @NameInMap("Data")
    public GetFactTableResponseBodyData data;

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

    public static GetFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFactTableResponseBody self = new GetFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetFactTableResponseBody setData(GetFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetFactTableResponseBodyData getData() {
        return this.data;
    }

    public GetFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetFactTableResponseBodyDataAttributeListDimRelationDTOList extends TeaModel {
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
         * <p>The ID of the dimension to which it belongs.</p>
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
         * <p>Buyer</p>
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
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetFactTableResponseBodyDataAttributeListDimRelationDTOList build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataAttributeListDimRelationDTOList self = new GetFactTableResponseBodyDataAttributeListDimRelationDTOList();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setAttributeDefaultValue(String attributeDefaultValue) {
            this.attributeDefaultValue = attributeDefaultValue;
            return this;
        }
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setHaveDenepency(Boolean haveDenepency) {
            this.haveDenepency = haveDenepency;
            return this;
        }
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRefBizObjectId(Long refBizObjectId) {
            this.refBizObjectId = refBizObjectId;
            return this;
        }
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRefDimRole(String refDimRole) {
            this.refDimRole = refDimRole;
            return this;
        }
        public String getRefDimRole() {
            return this.refDimRole;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRefDimRoleCn(String refDimRoleCn) {
            this.refDimRoleCn = refDimRoleCn;
            return this;
        }
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRefDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
            this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
            return this;
        }
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setRelationType(Integer relationType) {
            this.relationType = relationType;
            return this;
        }
        public Integer getRelationType() {
            return this.relationType;
        }

        public GetFactTableResponseBodyDataAttributeListDimRelationDTOList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetFactTableResponseBodyDataAttributeList extends TeaModel {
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
         * <p>The ID of the business activity to which the event belongs.</p>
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
         * <p>Payment number</p>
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
         * <p>Payment number description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension association information for the field.</p>
         */
        @NameInMap("DimRelationDTOList")
        public java.util.List<GetFactTableResponseBodyDataAttributeListDimRelationDTOList> dimRelationDTOList;

        /**
         * <p>The dimension ID.</p>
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
         * <p>223391</p>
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
         * <p>Indicates whether the field has a non-null constraint.</p>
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
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof_id</p>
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
         * <p>The partition sequence.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionSeq")
        public Integer partitionSeq;

        /**
         * <p>The time partition type.</p>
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
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The dimension attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetFactTableResponseBodyDataAttributeList build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataAttributeList self = new GetFactTableResponseBodyDataAttributeList();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeDataType(String attributeDataType) {
            this.attributeDataType = attributeDataType;
            return this;
        }
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeIsPartition(Boolean attributeIsPartition) {
            this.attributeIsPartition = attributeIsPartition;
            return this;
        }
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeLogic(String attributeLogic) {
            this.attributeLogic = attributeLogic;
            return this;
        }
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeScope(String attributeScope) {
            this.attributeScope = attributeScope;
            return this;
        }
        public String getAttributeScope() {
            return this.attributeScope;
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeSeq(Integer attributeSeq) {
            this.attributeSeq = attributeSeq;
            return this;
        }
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        public GetFactTableResponseBodyDataAttributeList setAttributeType(Integer attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public Integer getAttributeType() {
            return this.attributeType;
        }

        public GetFactTableResponseBodyDataAttributeList setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetFactTableResponseBodyDataAttributeList setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetFactTableResponseBodyDataAttributeList setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public GetFactTableResponseBodyDataAttributeList setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataAttributeList setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetFactTableResponseBodyDataAttributeList setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetFactTableResponseBodyDataAttributeList setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataAttributeList setDimRelationDTOList(java.util.List<GetFactTableResponseBodyDataAttributeListDimRelationDTOList> dimRelationDTOList) {
            this.dimRelationDTOList = dimRelationDTOList;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataAttributeListDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        public GetFactTableResponseBodyDataAttributeList setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetFactTableResponseBodyDataAttributeList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataAttributeList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataAttributeList setHasChildDependence(Boolean hasChildDependence) {
            this.hasChildDependence = hasChildDependence;
            return this;
        }
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        public GetFactTableResponseBodyDataAttributeList setHasOnline(Boolean hasOnline) {
            this.hasOnline = hasOnline;
            return this;
        }
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        public GetFactTableResponseBodyDataAttributeList setHotVal(Float hotVal) {
            this.hotVal = hotVal;
            return this;
        }
        public Float getHotVal() {
            return this.hotVal;
        }

        public GetFactTableResponseBodyDataAttributeList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataAttributeList setIsFk(Boolean isFk) {
            this.isFk = isFk;
            return this;
        }
        public Boolean getIsFk() {
            return this.isFk;
        }

        public GetFactTableResponseBodyDataAttributeList setIsNotNull(Boolean isNotNull) {
            this.isNotNull = isNotNull;
            return this;
        }
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        public GetFactTableResponseBodyDataAttributeList setIsPhysical(Boolean isPhysical) {
            this.isPhysical = isPhysical;
            return this;
        }
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        public GetFactTableResponseBodyDataAttributeList setIsPk(Boolean isPk) {
            this.isPk = isPk;
            return this;
        }
        public Boolean getIsPk() {
            return this.isPk;
        }

        public GetFactTableResponseBodyDataAttributeList setIsRepeat(Boolean isRepeat) {
            this.isRepeat = isRepeat;
            return this;
        }
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        public GetFactTableResponseBodyDataAttributeList setIsUnique(Boolean isUnique) {
            this.isUnique = isUnique;
            return this;
        }
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        public GetFactTableResponseBodyDataAttributeList setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataAttributeList setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataAttributeList setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetFactTableResponseBodyDataAttributeList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataAttributeList setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetFactTableResponseBodyDataAttributeList setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetFactTableResponseBodyDataAttributeList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataAttributeList setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataAttributeList setPartitionSeq(Integer partitionSeq) {
            this.partitionSeq = partitionSeq;
            return this;
        }
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        public GetFactTableResponseBodyDataAttributeList setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetFactTableResponseBodyDataAttributeList setRecommend(Boolean recommend) {
            this.recommend = recommend;
            return this;
        }
        public Boolean getRecommend() {
            return this.recommend;
        }

        public GetFactTableResponseBodyDataAttributeList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetFactTableResponseBodyDataAttributeList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataAttributeList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetFactTableResponseBodyDataAttributeList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataAttributeList setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents extends TeaModel {
        /**
         * <p>The ID of the approval process.</p>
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
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the contained business event.</p>
         * 
         * <strong>example:</strong>
         * <p>支付</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The data domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Indicates whether the business event is being deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Deleting")
        public Boolean deleting;

        /**
         * <p>The description of the contained business event.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment description</p>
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
         * <p>The ID of the contained business event.</p>
         * 
         * <strong>example:</strong>
         * <p>105</p>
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
         * <p>The English name of the contained business event.</p>
         * 
         * <strong>example:</strong>
         * <p>pay</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether the business event is going offline.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Offlining")
        public Boolean offlining;

        /**
         * <p>The online status.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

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
         * <p>Indicates whether the business event is being published.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Publishing")
        public Boolean publishing;

        /**
         * <p>The status of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivision type of the entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>Indicates whether the business event is being submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submitting")
        public Boolean submitting;

        /**
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The category of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents self = new GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setDeleting(Boolean deleting) {
            this.deleting = deleting;
            return this;
        }
        public Boolean getDeleting() {
            return this.deleting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setOfflining(Boolean offlining) {
            this.offlining = offlining;
            return this;
        }
        public Boolean getOfflining() {
            return this.offlining;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setPublishing(Boolean publishing) {
            this.publishing = publishing;
            return this;
        }
        public Boolean getPublishing() {
            return this.publishing;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setSubmitting(Boolean submitting) {
            this.submitting = submitting;
            return this;
        }
        public Boolean getSubmitting() {
            return this.submitting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses extends TeaModel {
        /**
         * <p>The ID of the approval process.</p>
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
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the precursor business process.</p>
         * 
         * <strong>example:</strong>
         * <p>下单</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The data domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Indicates whether the business event is being deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Deleting")
        public Boolean deleting;

        /**
         * <p>The description of the precursor business process.</p>
         * 
         * <strong>example:</strong>
         * <p>Order placement description</p>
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
         * <p>The ID of the precursor business process.</p>
         * 
         * <strong>example:</strong>
         * <p>106</p>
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
         * <p>The English name of the precursor business process.</p>
         * 
         * <strong>example:</strong>
         * <p>order</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether the business event is going offline.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Offlining")
        public Boolean offlining;

        /**
         * <p>The online status.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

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
         * <p>Indicates whether the business event is being published.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Publishing")
        public Boolean publishing;

        /**
         * <p>The status of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivision type of the entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>Indicates whether the business event is being submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submitting")
        public Boolean submitting;

        /**
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The category of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses self = new GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setDeleting(Boolean deleting) {
            this.deleting = deleting;
            return this;
        }
        public Boolean getDeleting() {
            return this.deleting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setOfflining(Boolean offlining) {
            this.offlining = offlining;
            return this;
        }
        public Boolean getOfflining() {
            return this.offlining;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setPublishing(Boolean publishing) {
            this.publishing = publishing;
            return this;
        }
        public Boolean getPublishing() {
            return this.publishing;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setSubmitting(Boolean submitting) {
            this.submitting = submitting;
            return this;
        }
        public Boolean getSubmitting() {
            return this.submitting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations extends TeaModel {
        /**
         * <p>The ID of the approval process.</p>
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
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the referenced entity.</p>
         * 
         * <strong>example:</strong>
         * <p>客户</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The data domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Indicates whether the business event is being deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Deleting")
        public Boolean deleting;

        /**
         * <p>The description of the referenced entity.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer description</p>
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
         * <p>The ID of the referenced entity.</p>
         * 
         * <strong>example:</strong>
         * <p>107</p>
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
         * <p>The English name of the referenced entity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether the business event is going offline.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Offlining")
        public Boolean offlining;

        /**
         * <p>The online status.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("OnlineStatus")
        public String onlineStatus;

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
         * <p>Indicates whether the business event is being published.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Publishing")
        public Boolean publishing;

        /**
         * <p>The status of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The subdivision type of the entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_EVENT</p>
         */
        @NameInMap("SubdividedType")
        public String subdividedType;

        /**
         * <p>Indicates whether the business event is being submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submitting")
        public Boolean submitting;

        /**
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The category of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>BIZ_PROCESS</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations self = new GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setApprovalStatus(String approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public String getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setDeleting(Boolean deleting) {
            this.deleting = deleting;
            return this;
        }
        public Boolean getDeleting() {
            return this.deleting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setOfflining(Boolean offlining) {
            this.offlining = offlining;
            return this;
        }
        public Boolean getOfflining() {
            return this.offlining;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setOnlineStatus(String onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public String getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setPublishing(Boolean publishing) {
            this.publishing = publishing;
            return this;
        }
        public Boolean getPublishing() {
            return this.publishing;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setSubdividedType(String subdividedType) {
            this.subdividedType = subdividedType;
            return this;
        }
        public String getSubdividedType() {
            return this.subdividedType;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setSubmitting(Boolean submitting) {
            this.submitting = submitting;
            return this;
        }
        public Boolean getSubmitting() {
            return this.submitting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS extends TeaModel {
        /**
         * <p>The ID of the approval process.</p>
         * 
         * <strong>example:</strong>
         * <p>901</p>
         */
        @NameInMap("ApprovalProcessId")
        public String approvalProcessId;

        /**
         * <p>The approval status code.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("ApprovalStatus")
        public Integer approvalStatus;

        /**
         * <p>The Chinese name of the business unit.</p>
         * 
         * <strong>example:</strong>
         * <p>交易</p>
         */
        @NameInMap("BizUnitCn")
        public String bizUnitCn;

        /**
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the business process.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事件</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The list of business events contained in the business process.</p>
         */
        @NameInMap("ContainedBizEvents")
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents> containedBizEvents;

        /**
         * <p>The data domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>214510</p>
         */
        @NameInMap("DataDomainId")
        public Long dataDomainId;

        /**
         * <p>Indicates whether the business event is being deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Deleting")
        public Boolean deleting;

        /**
         * <p>The description of the business process.</p>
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
         * <p>Indicates whether the business process has dependents.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasDependcy")
        public Boolean hasDependcy;

        /**
         * <p>The ID of the business process.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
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
         * <p>The English name of the business process.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of Chinese names of the nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("NodeCns")
        public java.util.List<String> nodeCns;

        /**
         * <p>The node names.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("NodeNames")
        public java.util.List<String> nodeNames;

        /**
         * <p>The list of node IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("Nodes")
        public java.util.List<Long> nodes;

        /**
         * <p>Indicates whether the business event is going offline.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Offlining")
        public Boolean offlining;

        /**
         * <p>The online status code.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("OnlineStatus")
        public Integer onlineStatus;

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
         * <p>The list of precursor business processes.</p>
         */
        @NameInMap("PrecursorBizProcesses")
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses> precursorBizProcesses;

        /**
         * <p>The ID of the associated project.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>Indicates whether the business event is being published.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Publishing")
        public Boolean publishing;

        /**
         * <p>The number of referenced fact tables.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RefFactTableCount")
        public Integer refFactTableCount;

        /**
         * <p>The list of referenced entities for the business process.</p>
         */
        @NameInMap("RefRelations")
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations> refRelations;

        /**
         * <p>The status of the business entity.</p>
         * 
         * <strong>example:</strong>
         * <p>201</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The submission comment.</p>
         * 
         * <strong>example:</strong>
         * <p>Add payment event</p>
         */
        @NameInMap("SubmitComment")
        public String submitComment;

        /**
         * <p>Indicates whether the business event is being submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submitting")
        public Boolean submitting;

        /**
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The type of the business activity.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS self = new GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setApprovalProcessId(String approvalProcessId) {
            this.approvalProcessId = approvalProcessId;
            return this;
        }
        public String getApprovalProcessId() {
            return this.approvalProcessId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setApprovalStatus(Integer approvalStatus) {
            this.approvalStatus = approvalStatus;
            return this;
        }
        public Integer getApprovalStatus() {
            return this.approvalStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setBizUnitCn(String bizUnitCn) {
            this.bizUnitCn = bizUnitCn;
            return this;
        }
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setContainedBizEvents(java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents> containedBizEvents) {
            this.containedBizEvents = containedBizEvents;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSContainedBizEvents> getContainedBizEvents() {
            return this.containedBizEvents;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setDataDomainId(Long dataDomainId) {
            this.dataDomainId = dataDomainId;
            return this;
        }
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setDeleting(Boolean deleting) {
            this.deleting = deleting;
            return this;
        }
        public Boolean getDeleting() {
            return this.deleting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setHasDependcy(Boolean hasDependcy) {
            this.hasDependcy = hasDependcy;
            return this;
        }
        public Boolean getHasDependcy() {
            return this.hasDependcy;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setNodeCns(java.util.List<String> nodeCns) {
            this.nodeCns = nodeCns;
            return this;
        }
        public java.util.List<String> getNodeCns() {
            return this.nodeCns;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setNodeNames(java.util.List<String> nodeNames) {
            this.nodeNames = nodeNames;
            return this;
        }
        public java.util.List<String> getNodeNames() {
            return this.nodeNames;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setNodes(java.util.List<Long> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<Long> getNodes() {
            return this.nodes;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setOfflining(Boolean offlining) {
            this.offlining = offlining;
            return this;
        }
        public Boolean getOfflining() {
            return this.offlining;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setOnlineStatus(Integer onlineStatus) {
            this.onlineStatus = onlineStatus;
            return this;
        }
        public Integer getOnlineStatus() {
            return this.onlineStatus;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setPrecursorBizProcesses(java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses> precursorBizProcesses) {
            this.precursorBizProcesses = precursorBizProcesses;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSPrecursorBizProcesses> getPrecursorBizProcesses() {
            return this.precursorBizProcesses;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setPublishing(Boolean publishing) {
            this.publishing = publishing;
            return this;
        }
        public Boolean getPublishing() {
            return this.publishing;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setRefFactTableCount(Integer refFactTableCount) {
            this.refFactTableCount = refFactTableCount;
            return this;
        }
        public Integer getRefFactTableCount() {
            return this.refFactTableCount;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setRefRelations(java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations> refRelations) {
            this.refRelations = refRelations;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOSRefRelations> getRefRelations() {
            return this.refRelations;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setSubmitComment(String submitComment) {
            this.submitComment = submitComment;
            return this;
        }
        public String getSubmitComment() {
            return this.submitComment;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setSubmitting(Boolean submitting) {
            this.submitting = submitting;
            return this;
        }
        public Boolean getSubmitting() {
            return this.submitting;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTODataDomain extends TeaModel {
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
         * <p>The business unit ID.</p>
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
         * <p>The data domain description.</p>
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
         * <p>Transaction/Payment</p>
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
         * <p>The data domain ID.</p>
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
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetFactTableResponseBodyDataFactTableDTODataDomain build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTODataDomain self = new GetFactTableResponseBodyDataFactTableDTODataDomain();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setAbbreviation(String abbreviation) {
            this.abbreviation = abbreviation;
            return this;
        }
        public String getAbbreviation() {
            return this.abbreviation;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setFullCn(String fullCn) {
            this.fullCn = fullCn;
            return this;
        }
        public String getFullCn() {
            return this.fullCn;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }
        public String getFullName() {
            return this.fullName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setParentDataDomainId(Long parentDataDomainId) {
            this.parentDataDomainId = parentDataDomainId;
            return this;
        }
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        public GetFactTableResponseBodyDataFactTableDTODataDomain setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOMainTable extends TeaModel {
        /**
         * <p>The main table description.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment details</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The globally unique identifier of the main table.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project_dev.payment</p>
         */
        @NameInMap("Guid")
        public String guid;

        /**
         * <p>Indicates whether it is a parameterized view.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsParamView")
        public Boolean isParamView;

        /**
         * <p>The modification timestamp of the main table.</p>
         * 
         * <strong>example:</strong>
         * <p>1797559200000</p>
         */
        @NameInMap("LastModifierTime")
        public Long lastModifierTime;

        /**
         * <p>The ID of the associated project.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The ID of the source main table.</p>
         * 
         * <strong>example:</strong>
         * <p>920</p>
         */
        @NameInMap("TableId")
        public String tableId;

        /**
         * <p>The name of the main table.</p>
         * 
         * <strong>example:</strong>
         * <p>payment</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <p>The type of the source logical table.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TableType")
        public Integer tableType;

        public static GetFactTableResponseBodyDataFactTableDTOMainTable build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOMainTable self = new GetFactTableResponseBodyDataFactTableDTOMainTable();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setGuid(String guid) {
            this.guid = guid;
            return this;
        }
        public String getGuid() {
            return this.guid;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setIsParamView(Boolean isParamView) {
            this.isParamView = isParamView;
            return this;
        }
        public Boolean getIsParamView() {
            return this.isParamView;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setLastModifierTime(Long lastModifierTime) {
            this.lastModifierTime = lastModifierTime;
            return this;
        }
        public Long getLastModifierTime() {
            return this.lastModifierTime;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public GetFactTableResponseBodyDataFactTableDTOMainTable setTableType(Integer tableType) {
            this.tableType = tableType;
            return this;
        }
        public Integer getTableType() {
            return this.tableType;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList extends TeaModel {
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
         * <p>The ID of the dimension to which it belongs.</p>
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
         * <p>Buyer</p>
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
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList self = new GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setAttributeDefaultValue(String attributeDefaultValue) {
            this.attributeDefaultValue = attributeDefaultValue;
            return this;
        }
        public String getAttributeDefaultValue() {
            return this.attributeDefaultValue;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setDimId(Long dimId) {
            this.dimId = dimId;
            return this;
        }
        public Long getDimId() {
            return this.dimId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setHaveDenepency(Boolean haveDenepency) {
            this.haveDenepency = haveDenepency;
            return this;
        }
        public Boolean getHaveDenepency() {
            return this.haveDenepency;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRefBizObjectId(Long refBizObjectId) {
            this.refBizObjectId = refBizObjectId;
            return this;
        }
        public Long getRefBizObjectId() {
            return this.refBizObjectId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRefDimRole(String refDimRole) {
            this.refDimRole = refDimRole;
            return this;
        }
        public String getRefDimRole() {
            return this.refDimRole;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRefDimRoleCn(String refDimRoleCn) {
            this.refDimRoleCn = refDimRoleCn;
            return this;
        }
        public String getRefDimRoleCn() {
            return this.refDimRoleCn;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRefDimensionPartitionMappingType(String refDimensionPartitionMappingType) {
            this.refDimensionPartitionMappingType = refDimensionPartitionMappingType;
            return this;
        }
        public String getRefDimensionPartitionMappingType() {
            return this.refDimensionPartitionMappingType;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setRelationType(Integer relationType) {
            this.relationType = relationType;
            return this;
        }
        public Integer getRelationType() {
            return this.relationType;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTOPkAttribute extends TeaModel {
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
         * <p>The ID of the business activity to which the event belongs.</p>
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
         * <p>Payment number</p>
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
         * <p>Payment number description</p>
         */
        @NameInMap("Des")
        public String des;

        /**
         * <p>The list of dimension association information for the primary key field.</p>
         */
        @NameInMap("DimRelationDTOList")
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList> dimRelationDTOList;

        /**
         * <p>The dimension ID.</p>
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
         * <p>223391</p>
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
         * <p>Indicates whether the field has a non-null constraint.</p>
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
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The English name of the field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aof_id</p>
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
         * <p>The partition sequence.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PartitionSeq")
        public Integer partitionSeq;

        /**
         * <p>The time partition type.</p>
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
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The dimension attribute type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static GetFactTableResponseBodyDataFactTableDTOPkAttribute build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTOPkAttribute self = new GetFactTableResponseBodyDataFactTableDTOPkAttribute();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeDataType(String attributeDataType) {
            this.attributeDataType = attributeDataType;
            return this;
        }
        public String getAttributeDataType() {
            return this.attributeDataType;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeIsPartition(Boolean attributeIsPartition) {
            this.attributeIsPartition = attributeIsPartition;
            return this;
        }
        public Boolean getAttributeIsPartition() {
            return this.attributeIsPartition;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeLogic(String attributeLogic) {
            this.attributeLogic = attributeLogic;
            return this;
        }
        public String getAttributeLogic() {
            return this.attributeLogic;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeScope(String attributeScope) {
            this.attributeScope = attributeScope;
            return this;
        }
        public String getAttributeScope() {
            return this.attributeScope;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeSeq(Integer attributeSeq) {
            this.attributeSeq = attributeSeq;
            return this;
        }
        public Integer getAttributeSeq() {
            return this.attributeSeq;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setAttributeType(Integer attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public Integer getAttributeType() {
            return this.attributeType;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setDimRelationDTOList(java.util.List<GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList> dimRelationDTOList) {
            this.dimRelationDTOList = dimRelationDTOList;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOPkAttributeDimRelationDTOList> getDimRelationDTOList() {
            return this.dimRelationDTOList;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setDimensionId(Long dimensionId) {
            this.dimensionId = dimensionId;
            return this;
        }
        public Long getDimensionId() {
            return this.dimensionId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setHasChildDependence(Boolean hasChildDependence) {
            this.hasChildDependence = hasChildDependence;
            return this;
        }
        public Boolean getHasChildDependence() {
            return this.hasChildDependence;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setHasOnline(Boolean hasOnline) {
            this.hasOnline = hasOnline;
            return this;
        }
        public Boolean getHasOnline() {
            return this.hasOnline;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setHotVal(Float hotVal) {
            this.hotVal = hotVal;
            return this;
        }
        public Float getHotVal() {
            return this.hotVal;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsFk(Boolean isFk) {
            this.isFk = isFk;
            return this;
        }
        public Boolean getIsFk() {
            return this.isFk;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsNotNull(Boolean isNotNull) {
            this.isNotNull = isNotNull;
            return this;
        }
        public Boolean getIsNotNull() {
            return this.isNotNull;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsPhysical(Boolean isPhysical) {
            this.isPhysical = isPhysical;
            return this;
        }
        public Boolean getIsPhysical() {
            return this.isPhysical;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsPk(Boolean isPk) {
            this.isPk = isPk;
            return this;
        }
        public Boolean getIsPk() {
            return this.isPk;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsRepeat(Boolean isRepeat) {
            this.isRepeat = isRepeat;
            return this;
        }
        public Boolean getIsRepeat() {
            return this.isRepeat;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setIsUnique(Boolean isUnique) {
            this.isUnique = isUnique;
            return this;
        }
        public Boolean getIsUnique() {
            return this.isUnique;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setPartitionSeq(Integer partitionSeq) {
            this.partitionSeq = partitionSeq;
            return this;
        }
        public Integer getPartitionSeq() {
            return this.partitionSeq;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setPartitionType(Integer partitionType) {
            this.partitionType = partitionType;
            return this;
        }
        public Integer getPartitionType() {
            return this.partitionType;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setRecommend(Boolean recommend) {
            this.recommend = recommend;
            return this;
        }
        public Boolean getRecommend() {
            return this.recommend;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetFactTableResponseBodyDataFactTableDTOPkAttribute setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

    public static class GetFactTableResponseBodyDataFactTableDTO extends TeaModel {
        /**
         * <p>Indicates whether a version upgrade is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AllowRebuild")
        public Boolean allowRebuild;

        /**
         * <p>The business end condition.</p>
         * 
         * <strong>example:</strong>
         * <p>status=&quot;DONE&quot;</p>
         */
        @NameInMap("BizEndCondition")
        public String bizEndCondition;

        /**
         * <p>The name of the business main table.</p>
         * 
         * <strong>example:</strong>
         * <p>payment</p>
         */
        @NameInMap("BizMainTable")
        public String bizMainTable;

        /**
         * <p>The filter condition for the business main table.</p>
         * 
         * <strong>example:</strong>
         * <p>amount&gt;0</p>
         */
        @NameInMap("BizMainTableCondition")
        public String bizMainTableCondition;

        /**
         * <p>The query statement for the main table.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT * FROM payment</p>
         */
        @NameInMap("BizMainTableLogic")
        public String bizMainTableLogic;

        /**
         * <p>The alias for the main table query.</p>
         * 
         * <strong>example:</strong>
         * <p>payment_src</p>
         */
        @NameInMap("BizMainTableLogicName")
        public String bizMainTableLogicName;

        /**
         * <p>The type of the business main table.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizMainTableType")
        public Integer bizMainTableType;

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
         * <p>The list of business process information associated with the fact table.</p>
         */
        @NameInMap("BizProcessDTOS")
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS> bizProcessDTOS;

        /**
         * <p>The list of business activity IDs associated with the fact table.</p>
         */
        @NameInMap("BizProcessIds")
        public java.util.List<Long> bizProcessIds;

        /**
         * <p>The business time column.</p>
         * 
         * <strong>example:</strong>
         * <p>pay_time</p>
         */
        @NameInMap("BizTimeColumn")
        public String bizTimeColumn;

        /**
         * <p>The business unit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The Chinese name of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>支付事实表</p>
         */
        @NameInMap("Cn")
        public String cn;

        /**
         * <p>The calculation method of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComputeType")
        public Integer computeType;

        /**
         * <p>The information about the data domain to which the fact table belongs.</p>
         */
        @NameInMap("DataDomain")
        public GetFactTableResponseBodyDataFactTableDTODataDomain dataDomain;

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
         * <p>The partitioning strategy for derived metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>bizdate</p>
         */
        @NameInMap("DerivedIndexPartition")
        public String derivedIndexPartition;

        /**
         * <p>The fact table description.</p>
         * 
         * <strong>example:</strong>
         * <p>Payment fact table description</p>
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
         * <p>Indicates whether an event time field is included.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasEventTimeAttribute")
        public Boolean hasEventTimeAttribute;

        /**
         * <p>Indicates whether a production version is available.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasProd")
        public Boolean hasProd;

        /**
         * <p>The ID of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Specifies whether the main table is a parameterized view.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsBizMainTableParamView")
        public Boolean isBizMainTableParamView;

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
         * <p>The main table information of the fact table.</p>
         */
        @NameInMap("MainTable")
        public GetFactTableResponseBodyDataFactTableDTOMainTable mainTable;

        /**
         * <p>The lifecycle of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("ModelLifecycle")
        public Integer modelLifecycle;

        /**
         * <p>The model type of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ModelType")
        public Integer modelType;

        /**
         * <p>The English name of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether publishing is required.</p>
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
         * <p>The calculation period type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodType")
        public Integer periodType;

        /**
         * <p>The primary key field information of the fact table.</p>
         */
        @NameInMap("PkAttribute")
        public GetFactTableResponseBodyDataFactTableDTOPkAttribute pkAttribute;

        /**
         * <p>The Chinese name of the project.</p>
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
         * <p>The English name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The development status.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The suffix type of the table name.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SuffixType")
        public Integer suffixType;

        /**
         * <p>The ID of the tenant to which it belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        public static GetFactTableResponseBodyDataFactTableDTO build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyDataFactTableDTO self = new GetFactTableResponseBodyDataFactTableDTO();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyDataFactTableDTO setAllowRebuild(Boolean allowRebuild) {
            this.allowRebuild = allowRebuild;
            return this;
        }
        public Boolean getAllowRebuild() {
            return this.allowRebuild;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizEndCondition(String bizEndCondition) {
            this.bizEndCondition = bizEndCondition;
            return this;
        }
        public String getBizEndCondition() {
            return this.bizEndCondition;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizMainTable(String bizMainTable) {
            this.bizMainTable = bizMainTable;
            return this;
        }
        public String getBizMainTable() {
            return this.bizMainTable;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizMainTableCondition(String bizMainTableCondition) {
            this.bizMainTableCondition = bizMainTableCondition;
            return this;
        }
        public String getBizMainTableCondition() {
            return this.bizMainTableCondition;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizMainTableLogic(String bizMainTableLogic) {
            this.bizMainTableLogic = bizMainTableLogic;
            return this;
        }
        public String getBizMainTableLogic() {
            return this.bizMainTableLogic;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizMainTableLogicName(String bizMainTableLogicName) {
            this.bizMainTableLogicName = bizMainTableLogicName;
            return this;
        }
        public String getBizMainTableLogicName() {
            return this.bizMainTableLogicName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizMainTableType(Integer bizMainTableType) {
            this.bizMainTableType = bizMainTableType;
            return this;
        }
        public Integer getBizMainTableType() {
            return this.bizMainTableType;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizOwner(String bizOwner) {
            this.bizOwner = bizOwner;
            return this;
        }
        public String getBizOwner() {
            return this.bizOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizOwnerName(String bizOwnerName) {
            this.bizOwnerName = bizOwnerName;
            return this;
        }
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizProcessDTOS(java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS> bizProcessDTOS) {
            this.bizProcessDTOS = bizProcessDTOS;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataFactTableDTOBizProcessDTOS> getBizProcessDTOS() {
            return this.bizProcessDTOS;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizProcessIds(java.util.List<Long> bizProcessIds) {
            this.bizProcessIds = bizProcessIds;
            return this;
        }
        public java.util.List<Long> getBizProcessIds() {
            return this.bizProcessIds;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizTimeColumn(String bizTimeColumn) {
            this.bizTimeColumn = bizTimeColumn;
            return this;
        }
        public String getBizTimeColumn() {
            return this.bizTimeColumn;
        }

        public GetFactTableResponseBodyDataFactTableDTO setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetFactTableResponseBodyDataFactTableDTO setCn(String cn) {
            this.cn = cn;
            return this;
        }
        public String getCn() {
            return this.cn;
        }

        public GetFactTableResponseBodyDataFactTableDTO setComputeType(Integer computeType) {
            this.computeType = computeType;
            return this;
        }
        public Integer getComputeType() {
            return this.computeType;
        }

        public GetFactTableResponseBodyDataFactTableDTO setDataDomain(GetFactTableResponseBodyDataFactTableDTODataDomain dataDomain) {
            this.dataDomain = dataDomain;
            return this;
        }
        public GetFactTableResponseBodyDataFactTableDTODataDomain getDataDomain() {
            return this.dataDomain;
        }

        public GetFactTableResponseBodyDataFactTableDTO setDataOwner(String dataOwner) {
            this.dataOwner = dataOwner;
            return this;
        }
        public String getDataOwner() {
            return this.dataOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTO setDataOwnerName(String dataOwnerName) {
            this.dataOwnerName = dataOwnerName;
            return this;
        }
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setDerivedIndexPartition(String derivedIndexPartition) {
            this.derivedIndexPartition = derivedIndexPartition;
            return this;
        }
        public String getDerivedIndexPartition() {
            return this.derivedIndexPartition;
        }

        public GetFactTableResponseBodyDataFactTableDTO setDes(String des) {
            this.des = des;
            return this;
        }
        public String getDes() {
            return this.des;
        }

        public GetFactTableResponseBodyDataFactTableDTO setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetFactTableResponseBodyDataFactTableDTO setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetFactTableResponseBodyDataFactTableDTO setHasEventTimeAttribute(Boolean hasEventTimeAttribute) {
            this.hasEventTimeAttribute = hasEventTimeAttribute;
            return this;
        }
        public Boolean getHasEventTimeAttribute() {
            return this.hasEventTimeAttribute;
        }

        public GetFactTableResponseBodyDataFactTableDTO setHasProd(Boolean hasProd) {
            this.hasProd = hasProd;
            return this;
        }
        public Boolean getHasProd() {
            return this.hasProd;
        }

        public GetFactTableResponseBodyDataFactTableDTO setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetFactTableResponseBodyDataFactTableDTO setIsBizMainTableParamView(Boolean isBizMainTableParamView) {
            this.isBizMainTableParamView = isBizMainTableParamView;
            return this;
        }
        public Boolean getIsBizMainTableParamView() {
            return this.isBizMainTableParamView;
        }

        public GetFactTableResponseBodyDataFactTableDTO setLastModifier(String lastModifier) {
            this.lastModifier = lastModifier;
            return this;
        }
        public String getLastModifier() {
            return this.lastModifier;
        }

        public GetFactTableResponseBodyDataFactTableDTO setLastModifierName(String lastModifierName) {
            this.lastModifierName = lastModifierName;
            return this;
        }
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setMainTable(GetFactTableResponseBodyDataFactTableDTOMainTable mainTable) {
            this.mainTable = mainTable;
            return this;
        }
        public GetFactTableResponseBodyDataFactTableDTOMainTable getMainTable() {
            return this.mainTable;
        }

        public GetFactTableResponseBodyDataFactTableDTO setModelLifecycle(Integer modelLifecycle) {
            this.modelLifecycle = modelLifecycle;
            return this;
        }
        public Integer getModelLifecycle() {
            return this.modelLifecycle;
        }

        public GetFactTableResponseBodyDataFactTableDTO setModelType(Integer modelType) {
            this.modelType = modelType;
            return this;
        }
        public Integer getModelType() {
            return this.modelType;
        }

        public GetFactTableResponseBodyDataFactTableDTO setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFactTableResponseBodyDataFactTableDTO setNeedPublish(Boolean needPublish) {
            this.needPublish = needPublish;
            return this;
        }
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        public GetFactTableResponseBodyDataFactTableDTO setOpsOwner(String opsOwner) {
            this.opsOwner = opsOwner;
            return this;
        }
        public String getOpsOwner() {
            return this.opsOwner;
        }

        public GetFactTableResponseBodyDataFactTableDTO setOpsOwnerName(String opsOwnerName) {
            this.opsOwnerName = opsOwnerName;
            return this;
        }
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFactTableResponseBodyDataFactTableDTO setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setPeriodType(Integer periodType) {
            this.periodType = periodType;
            return this;
        }
        public Integer getPeriodType() {
            return this.periodType;
        }

        public GetFactTableResponseBodyDataFactTableDTO setPkAttribute(GetFactTableResponseBodyDataFactTableDTOPkAttribute pkAttribute) {
            this.pkAttribute = pkAttribute;
            return this;
        }
        public GetFactTableResponseBodyDataFactTableDTOPkAttribute getPkAttribute() {
            return this.pkAttribute;
        }

        public GetFactTableResponseBodyDataFactTableDTO setProjectCn(String projectCn) {
            this.projectCn = projectCn;
            return this;
        }
        public String getProjectCn() {
            return this.projectCn;
        }

        public GetFactTableResponseBodyDataFactTableDTO setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetFactTableResponseBodyDataFactTableDTO setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetFactTableResponseBodyDataFactTableDTO setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public GetFactTableResponseBodyDataFactTableDTO setSuffixType(Integer suffixType) {
            this.suffixType = suffixType;
            return this;
        }
        public Integer getSuffixType() {
            return this.suffixType;
        }

        public GetFactTableResponseBodyDataFactTableDTO setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

    }

    public static class GetFactTableResponseBodyData extends TeaModel {
        /**
         * <p>The list of fields in the fact table.</p>
         */
        @NameInMap("AttributeList")
        public java.util.List<GetFactTableResponseBodyDataAttributeList> attributeList;

        /**
         * <p>The fact table information.</p>
         */
        @NameInMap("FactTableDTO")
        public GetFactTableResponseBodyDataFactTableDTO factTableDTO;

        /**
         * <p>The scheduling configuration string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;modelId&quot;:223390,&quot;basicInfo&quot;:{&quot;logicalTableName&quot;:&quot;fct_c21c3ac0af&quot;,&quot;operatorType&quot;:&quot;ONE_SERVICE_SQL&quot;}}</p>
         */
        @NameInMap("LogicalTableScheduleConfigJson")
        public String logicalTableScheduleConfigJson;

        public static GetFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetFactTableResponseBodyData self = new GetFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetFactTableResponseBodyData setAttributeList(java.util.List<GetFactTableResponseBodyDataAttributeList> attributeList) {
            this.attributeList = attributeList;
            return this;
        }
        public java.util.List<GetFactTableResponseBodyDataAttributeList> getAttributeList() {
            return this.attributeList;
        }

        public GetFactTableResponseBodyData setFactTableDTO(GetFactTableResponseBodyDataFactTableDTO factTableDTO) {
            this.factTableDTO = factTableDTO;
            return this;
        }
        public GetFactTableResponseBodyDataFactTableDTO getFactTableDTO() {
            return this.factTableDTO;
        }

        public GetFactTableResponseBodyData setLogicalTableScheduleConfigJson(String logicalTableScheduleConfigJson) {
            this.logicalTableScheduleConfigJson = logicalTableScheduleConfigJson;
            return this;
        }
        public String getLogicalTableScheduleConfigJson() {
            return this.logicalTableScheduleConfigJson;
        }

    }

}
