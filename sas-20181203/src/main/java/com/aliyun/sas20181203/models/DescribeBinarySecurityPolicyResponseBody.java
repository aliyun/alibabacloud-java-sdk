// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeBinarySecurityPolicyResponseBody extends TeaModel {
    @NameInMap("BinarySecurityPolicy")
    public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy binarySecurityPolicy;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeBinarySecurityPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeBinarySecurityPolicyResponseBody self = new DescribeBinarySecurityPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeBinarySecurityPolicyResponseBody setBinarySecurityPolicy(DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy binarySecurityPolicy) {
        this.binarySecurityPolicy = binarySecurityPolicy;
        return this;
    }
    public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy getBinarySecurityPolicy() {
        return this.binarySecurityPolicy;
    }

    public DescribeBinarySecurityPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy extends TeaModel {
        @NameInMap("Name")
        public String name;

        @NameInMap("Namespaces")
        public java.util.List<String> namespaces;

        @NameInMap("Policy")
        public java.util.Map<String, ?> policy;

        @NameInMap("Remark")
        public String remark;

        @NameInMap("Status")
        public String status;

        public static DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy build(java.util.Map<String, ?> map) throws Exception {
            DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy self = new DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy();
            return TeaModel.build(map, self);
        }

        public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy setNamespaces(java.util.List<String> namespaces) {
            this.namespaces = namespaces;
            return this;
        }
        public java.util.List<String> getNamespaces() {
            return this.namespaces;
        }

        public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy setPolicy(java.util.Map<String, ?> policy) {
            this.policy = policy;
            return this;
        }
        public java.util.Map<String, ?> getPolicy() {
            return this.policy;
        }

        public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public DescribeBinarySecurityPolicyResponseBodyBinarySecurityPolicy setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
