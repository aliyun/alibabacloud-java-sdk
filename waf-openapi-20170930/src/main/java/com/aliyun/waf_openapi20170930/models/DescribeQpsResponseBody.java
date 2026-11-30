// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeQpsResponseBody extends TeaModel {
    @NameInMap("Items")
    public DescribeQpsResponseBodyItems items;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("TimeScope")
    public DescribeQpsResponseBodyTimeScope timeScope;

    public static DescribeQpsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeQpsResponseBody self = new DescribeQpsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeQpsResponseBody setItems(DescribeQpsResponseBodyItems items) {
        this.items = items;
        return this;
    }
    public DescribeQpsResponseBodyItems getItems() {
        return this.items;
    }

    public DescribeQpsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeQpsResponseBody setTimeScope(DescribeQpsResponseBodyTimeScope timeScope) {
        this.timeScope = timeScope;
        return this;
    }
    public DescribeQpsResponseBodyTimeScope getTimeScope() {
        return this.timeScope;
    }

    public static class DescribeQpsResponseBodyItems extends TeaModel {
        @NameInMap("Qps")
        public java.util.List<String> qps;

        public static DescribeQpsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeQpsResponseBodyItems self = new DescribeQpsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeQpsResponseBodyItems setQps(java.util.List<String> qps) {
            this.qps = qps;
            return this;
        }
        public java.util.List<String> getQps() {
            return this.qps;
        }

    }

    public static class DescribeQpsResponseBodyTimeScope extends TeaModel {
        @NameInMap("End")
        public Long end;

        @NameInMap("Start")
        public Long start;

        @NameInMap("Step")
        public Integer step;

        public static DescribeQpsResponseBodyTimeScope build(java.util.Map<String, ?> map) throws Exception {
            DescribeQpsResponseBodyTimeScope self = new DescribeQpsResponseBodyTimeScope();
            return TeaModel.build(map, self);
        }

        public DescribeQpsResponseBodyTimeScope setEnd(Long end) {
            this.end = end;
            return this;
        }
        public Long getEnd() {
            return this.end;
        }

        public DescribeQpsResponseBodyTimeScope setStart(Long start) {
            this.start = start;
            return this;
        }
        public Long getStart() {
            return this.start;
        }

        public DescribeQpsResponseBodyTimeScope setStep(Integer step) {
            this.step = step;
            return this;
        }
        public Integer getStep() {
            return this.step;
        }

    }

}
