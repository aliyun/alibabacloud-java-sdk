// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasLeftConditionResponseBody extends TeaModel {
    @NameInMap("ConditionList")
    public java.util.List<DescribeSasLeftConditionResponseBodyConditionList> conditionList;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeSasLeftConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasLeftConditionResponseBody self = new DescribeSasLeftConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasLeftConditionResponseBody setConditionList(java.util.List<DescribeSasLeftConditionResponseBodyConditionList> conditionList) {
        this.conditionList = conditionList;
        return this;
    }
    public java.util.List<DescribeSasLeftConditionResponseBodyConditionList> getConditionList() {
        return this.conditionList;
    }

    public DescribeSasLeftConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeSasLeftConditionResponseBodyConditionList extends TeaModel {
        @NameInMap("Count")
        public Integer count;

        @NameInMap("Id")
        public String id;

        @NameInMap("Name")
        public String name;

        public static DescribeSasLeftConditionResponseBodyConditionList build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasLeftConditionResponseBodyConditionList self = new DescribeSasLeftConditionResponseBodyConditionList();
            return TeaModel.build(map, self);
        }

        public DescribeSasLeftConditionResponseBodyConditionList setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeSasLeftConditionResponseBodyConditionList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeSasLeftConditionResponseBodyConditionList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
