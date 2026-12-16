// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeModelClassListRequest extends TeaModel {
    /**
     * <p>The specification code used for exact filtering. The filtered results represent the intersection of the associated database family and the model support scope.</p>
     * 
     * <strong>example:</strong>
     * <p>polar.ai.g8.2xlarge</p>
     */
    @NameInMap("ClassCode")
    public String classCode;

    /**
     * <p>The name of the model asset. For public models, use the platform model name. For custom models, use CustomModelName.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-32B</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The model type. Valid values: public and custom. If this parameter is not empty, ModelName must also be provided.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The associated database type. Valid values: mysql and pg. If this parameter is not provided or is left empty, the default value is pg. This parameter is independent of the inference engine.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql</p>
     */
    @NameInMap("RelatedDBType")
    public String relatedDBType;

    public static DescribeModelClassListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeModelClassListRequest self = new DescribeModelClassListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeModelClassListRequest setClassCode(String classCode) {
        this.classCode = classCode;
        return this;
    }
    public String getClassCode() {
        return this.classCode;
    }

    public DescribeModelClassListRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public DescribeModelClassListRequest setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public DescribeModelClassListRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeModelClassListRequest setRelatedDBType(String relatedDBType) {
        this.relatedDBType = relatedDBType;
        return this;
    }
    public String getRelatedDBType() {
        return this.relatedDBType;
    }

}
