// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ObserveGroupPromInstance extends TeaModel {
    /**
     * <p>Prometheus 实例 ID，如 rw-xxxxxxxxxx。</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>实例来源：system 表示系统根据 workspace/UModel 自动识别，custom 表示用户在控制台手动选择。</p>
     */
    @NameInMap("kind")
    public String kind;

    /**
     * <p>Prometheus 实例所在地域。为空时后端按观测分组所属 workspace 地域补齐。</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>记录写入或选择时间，格式 yyyy-MM-dd HH:mm:ss。</p>
     */
    @NameInMap("time")
    public String time;

    public static ObserveGroupPromInstance build(java.util.Map<String, ?> map) throws Exception {
        ObserveGroupPromInstance self = new ObserveGroupPromInstance();
        return TeaModel.build(map, self);
    }

    public ObserveGroupPromInstance setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ObserveGroupPromInstance setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public ObserveGroupPromInstance setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ObserveGroupPromInstance setTime(String time) {
        this.time = time;
        return this;
    }
    public String getTime() {
        return this.time;
    }

}
