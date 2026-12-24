// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupGoldenMetricInstancePoint extends TeaModel {
    /**
     * <p>样本 Unix 时间戳，单位为秒。</p>
     */
    @NameInMap("time")
    public Long time;

    /**
     * <p>指标样本值。</p>
     */
    @NameInMap("value")
    public Double value;

    public static ObserveGroupGoldenMetricInstancePoint build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupGoldenMetricInstancePoint self = new ObserveGroupGoldenMetricInstancePoint();
        return TeaModel.build(map, self);
    }

    public ObserveGroupGoldenMetricInstancePoint setTime(Long time) {
        this.time = time;
        return this;
    }
    public Long getTime() {
        return this.time;
    }

    public ObserveGroupGoldenMetricInstancePoint setValue(Double value) {
        this.value = value;
        return this;
    }
    public Double getValue() {
        return this.value;
    }

}
