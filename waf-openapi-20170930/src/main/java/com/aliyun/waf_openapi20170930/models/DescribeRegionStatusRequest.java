// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeRegionStatusRequest extends TeaModel {
    @NameInMap("InstanceSource")
    public String instanceSource;

    @NameInMap("Lang")
    public String lang;

    @NameInMap("Region")
    public String region;

    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeRegionStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionStatusRequest self = new DescribeRegionStatusRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRegionStatusRequest setInstanceSource(String instanceSource) {
        this.instanceSource = instanceSource;
        return this;
    }
    public String getInstanceSource() {
        return this.instanceSource;
    }

    public DescribeRegionStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeRegionStatusRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeRegionStatusRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
