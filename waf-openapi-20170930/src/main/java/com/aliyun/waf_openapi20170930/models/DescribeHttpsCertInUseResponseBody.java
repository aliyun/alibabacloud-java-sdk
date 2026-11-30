// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeHttpsCertInUseResponseBody extends TeaModel {
    @NameInMap("CertContent")
    public String certContent;

    @NameInMap("CertId")
    public String certId;

    @NameInMap("CertKey")
    public String certKey;

    @NameInMap("CertName")
    public String certName;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeHttpsCertInUseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeHttpsCertInUseResponseBody self = new DescribeHttpsCertInUseResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeHttpsCertInUseResponseBody setCertContent(String certContent) {
        this.certContent = certContent;
        return this;
    }
    public String getCertContent() {
        return this.certContent;
    }

    public DescribeHttpsCertInUseResponseBody setCertId(String certId) {
        this.certId = certId;
        return this;
    }
    public String getCertId() {
        return this.certId;
    }

    public DescribeHttpsCertInUseResponseBody setCertKey(String certKey) {
        this.certKey = certKey;
        return this;
    }
    public String getCertKey() {
        return this.certKey;
    }

    public DescribeHttpsCertInUseResponseBody setCertName(String certName) {
        this.certName = certName;
        return this;
    }
    public String getCertName() {
        return this.certName;
    }

    public DescribeHttpsCertInUseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
