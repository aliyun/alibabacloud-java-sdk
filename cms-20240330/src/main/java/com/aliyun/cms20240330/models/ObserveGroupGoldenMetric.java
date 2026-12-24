// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupGoldenMetric extends TeaModel {
    /**
     * <p>聚合方式。</p>
     */
    @NameInMap("aggregation")
    public String aggregation;

    /**
     * <p>指标唯一标识。</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>采样周期秒数。</p>
     */
    @NameInMap("intervalSeconds")
    public Long intervalSeconds;

    /**
     * <p>指标名。</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>指标英文名称。</p>
     */
    @NameInMap("nameEn")
    public String nameEn;

    /**
     * <p>指标中文名称。</p>
     */
    @NameInMap("nameZh")
    public String nameZh;

    /**
     * <p>指标可用性。</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>指标单位。</p>
     */
    @NameInMap("unit")
    public String unit;

    public static ObserveGroupGoldenMetric build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupGoldenMetric self = new ObserveGroupGoldenMetric();
        return TeaModel.build(map, self);
    }

    public ObserveGroupGoldenMetric setAggregation(String aggregation) {
        this.aggregation = aggregation;
        return this;
    }
    public String getAggregation() {
        return this.aggregation;
    }

    public ObserveGroupGoldenMetric setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ObserveGroupGoldenMetric setIntervalSeconds(Long intervalSeconds) {
        this.intervalSeconds = intervalSeconds;
        return this;
    }
    public Long getIntervalSeconds() {
        return this.intervalSeconds;
    }

    public ObserveGroupGoldenMetric setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ObserveGroupGoldenMetric setNameEn(String nameEn) {
        this.nameEn = nameEn;
        return this;
    }
    public String getNameEn() {
        return this.nameEn;
    }

    public ObserveGroupGoldenMetric setNameZh(String nameZh) {
        this.nameZh = nameZh;
        return this;
    }
    public String getNameZh() {
        return this.nameZh;
    }

    public ObserveGroupGoldenMetric setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ObserveGroupGoldenMetric setUnit(String unit) {
        this.unit = unit;
        return this;
    }
    public String getUnit() {
        return this.unit;
    }

}
