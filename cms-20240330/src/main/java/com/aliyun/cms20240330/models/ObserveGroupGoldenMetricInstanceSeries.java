// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupGoldenMetricInstanceSeries extends TeaModel {
    /**
     * <p>实体键。</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>实例指标样本。</p>
     */
    @NameInMap("points")
    public java.util.List<ObserveGroupGoldenMetricInstancePoint> points;

    /**
     * <p>资源地域。</p>
     */
    @NameInMap("region")
    public String region;

    public static ObserveGroupGoldenMetricInstanceSeries build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupGoldenMetricInstanceSeries self = new ObserveGroupGoldenMetricInstanceSeries();
        return TeaModel.build(map, self);
    }

    public ObserveGroupGoldenMetricInstanceSeries setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public ObserveGroupGoldenMetricInstanceSeries setPoints(java.util.List<ObserveGroupGoldenMetricInstancePoint> points) {
        this.points = points;
        return this;
    }
    public java.util.List<ObserveGroupGoldenMetricInstancePoint> getPoints() {
        return this.points;
    }

    public ObserveGroupGoldenMetricInstanceSeries setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
