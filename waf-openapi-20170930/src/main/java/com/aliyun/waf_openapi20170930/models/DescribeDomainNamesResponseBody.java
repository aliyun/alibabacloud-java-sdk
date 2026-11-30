// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeDomainNamesResponseBody extends TeaModel {
    @NameInMap("DomainNames")
    public DescribeDomainNamesResponseBodyDomainNames domainNames;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeDomainNamesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainNamesResponseBody self = new DescribeDomainNamesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainNamesResponseBody setDomainNames(DescribeDomainNamesResponseBodyDomainNames domainNames) {
        this.domainNames = domainNames;
        return this;
    }
    public DescribeDomainNamesResponseBodyDomainNames getDomainNames() {
        return this.domainNames;
    }

    public DescribeDomainNamesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeDomainNamesResponseBodyDomainNames extends TeaModel {
        @NameInMap("DomainName")
        public java.util.List<String> domainName;

        public static DescribeDomainNamesResponseBodyDomainNames build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainNamesResponseBodyDomainNames self = new DescribeDomainNamesResponseBodyDomainNames();
            return TeaModel.build(map, self);
        }

        public DescribeDomainNamesResponseBodyDomainNames setDomainName(java.util.List<String> domainName) {
            this.domainName = domainName;
            return this;
        }
        public java.util.List<String> getDomainName() {
            return this.domainName;
        }

    }

}
