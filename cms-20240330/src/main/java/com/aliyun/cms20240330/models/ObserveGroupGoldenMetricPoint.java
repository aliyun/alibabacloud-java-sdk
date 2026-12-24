// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupGoldenMetricPoint extends TeaModel {
    /**
     * <p>有样本的成员数量。</p>
     */
    @NameInMap("covered")
    public Integer covered;

    /**
     * <p>成员数量。</p>
     */
    @NameInMap("members")
    public Integer members;

    /**
     * <p>样本的 Unix 毫秒时间戳。</p>
     */
    @NameInMap("time")
    public Long time;

    /**
     * <p>指标样本值。</p>
     */
    @NameInMap("value")
    public Double value;

    public static ObserveGroupGoldenMetricPoint build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupGoldenMetricPoint self = new ObserveGroupGoldenMetricPoint();
        return TeaModel.build(map, self);
    }

    public ObserveGroupGoldenMetricPoint setCovered(Integer covered) {
        this.covered = covered;
        return this;
    }
    public Integer getCovered() {
        return this.covered;
    }

    public ObserveGroupGoldenMetricPoint setMembers(Integer members) {
        this.members = members;
        return this;
    }
    public Integer getMembers() {
        return this.members;
    }

    public ObserveGroupGoldenMetricPoint setTime(Long time) {
        this.time = time;
        return this;
    }
    public Long getTime() {
        return this.time;
    }

    public ObserveGroupGoldenMetricPoint setValue(Double value) {
        this.value = value;
        return this;
    }
    public Double getValue() {
        return this.value;
    }

}
