// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAttestorResponseBody extends TeaModel {
    @NameInMap("Attestor")
    public DescribeAttestorResponseBodyAttestor attestor;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeAttestorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAttestorResponseBody self = new DescribeAttestorResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAttestorResponseBody setAttestor(DescribeAttestorResponseBodyAttestor attestor) {
        this.attestor = attestor;
        return this;
    }
    public DescribeAttestorResponseBodyAttestor getAttestor() {
        return this.attestor;
    }

    public DescribeAttestorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeAttestorResponseBodyAttestor extends TeaModel {
        @NameInMap("KeyId")
        public String keyId;

        @NameInMap("KeyRegionId")
        public String keyRegionId;

        @NameInMap("KeyVersionId")
        public String keyVersionId;

        @NameInMap("Name")
        public String name;

        @NameInMap("Remark")
        public String remark;

        public static DescribeAttestorResponseBodyAttestor build(java.util.Map<String, ?> map) throws Exception {
            DescribeAttestorResponseBodyAttestor self = new DescribeAttestorResponseBodyAttestor();
            return TeaModel.build(map, self);
        }

        public DescribeAttestorResponseBodyAttestor setKeyId(String keyId) {
            this.keyId = keyId;
            return this;
        }
        public String getKeyId() {
            return this.keyId;
        }

        public DescribeAttestorResponseBodyAttestor setKeyRegionId(String keyRegionId) {
            this.keyRegionId = keyRegionId;
            return this;
        }
        public String getKeyRegionId() {
            return this.keyRegionId;
        }

        public DescribeAttestorResponseBodyAttestor setKeyVersionId(String keyVersionId) {
            this.keyVersionId = keyVersionId;
            return this;
        }
        public String getKeyVersionId() {
            return this.keyVersionId;
        }

        public DescribeAttestorResponseBodyAttestor setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAttestorResponseBodyAttestor setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

    }

}
