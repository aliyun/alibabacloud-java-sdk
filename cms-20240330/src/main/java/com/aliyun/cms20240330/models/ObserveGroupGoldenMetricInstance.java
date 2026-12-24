// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupGoldenMetricInstance extends TeaModel {
    /**
     * <p>实体标识字段。</p>
     */
    @NameInMap("identityField")
    public String identityField;

    /**
     * <p>实体键。</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>资源地域。</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>样本值。</p>
     */
    @NameInMap("value")
    public Double value;

    public static ObserveGroupGoldenMetricInstance build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupGoldenMetricInstance self = new ObserveGroupGoldenMetricInstance();
        return TeaModel.build(map, self);
    }

    public ObserveGroupGoldenMetricInstance setIdentityField(String identityField) {
        this.identityField = identityField;
        return this;
    }
    public String getIdentityField() {
        return this.identityField;
    }

    public ObserveGroupGoldenMetricInstance setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public ObserveGroupGoldenMetricInstance setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ObserveGroupGoldenMetricInstance setValue(Double value) {
        this.value = value;
        return this;
    }
    public Double getValue() {
        return this.value;
    }

}
