// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribePackageResponseBody extends TeaModel {
    @NameInMap("ExpireTime")
    public Long expireTime;

    @NameInMap("InstanceId")
    public String instanceId;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Rules")
    public DescribePackageResponseBodyRules rules;

    @NameInMap("Version")
    public String version;

    public static DescribePackageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePackageResponseBody self = new DescribePackageResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePackageResponseBody setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public DescribePackageResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribePackageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePackageResponseBody setRules(DescribePackageResponseBodyRules rules) {
        this.rules = rules;
        return this;
    }
    public DescribePackageResponseBodyRules getRules() {
        return this.rules;
    }

    public DescribePackageResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class DescribePackageResponseBodyRules extends TeaModel {
        @NameInMap("Rule")
        public java.util.List<String> rule;

        public static DescribePackageResponseBodyRules build(java.util.Map<String, ?> map) throws Exception {
            DescribePackageResponseBodyRules self = new DescribePackageResponseBodyRules();
            return TeaModel.build(map, self);
        }

        public DescribePackageResponseBodyRules setRule(java.util.List<String> rule) {
            this.rule = rule;
            return this;
        }
        public java.util.List<String> getRule() {
            return this.rule;
        }

    }

}
