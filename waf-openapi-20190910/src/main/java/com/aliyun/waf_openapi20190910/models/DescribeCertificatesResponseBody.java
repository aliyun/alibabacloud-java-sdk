// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeCertificatesResponseBody extends TeaModel {
    /**
     * <p>The information about the SSL certificates associated with the domain name.</p>
     */
    @NameInMap("Certificates")
    public java.util.List<DescribeCertificatesResponseBodyCertificates> certificates;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ECF65091-3704-55D5-BC88-EC208B0E238C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeCertificatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCertificatesResponseBody self = new DescribeCertificatesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCertificatesResponseBody setCertificates(java.util.List<DescribeCertificatesResponseBodyCertificates> certificates) {
        this.certificates = certificates;
        return this;
    }
    public java.util.List<DescribeCertificatesResponseBodyCertificates> getCertificates() {
        return this.certificates;
    }

    public DescribeCertificatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeCertificatesResponseBodyCertificates extends TeaModel {
        /**
         * <p>The ID of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>2329260</p>
         */
        @NameInMap("CertificateId")
        public Long certificateId;

        /**
         * <p>The name of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>*.aliyundoc.com</p>
         */
        @NameInMap("CertificateName")
        public String certificateName;

        /**
         * <p>The domain name bound to the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>*.aliyundoc.com</p>
         */
        @NameInMap("CommonName")
        public String commonName;

        /**
         * <p>The expiration time of the certificate. The value is a UNIX timestamp in milliseconds. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1971273600000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>Specifies whether the certificate is currently used by the domain name. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsUsing")
        public Boolean isUsing;

        /**
         * <p>The list of SAN extension attributes of the certificate.</p>
         */
        @NameInMap("Sans")
        public java.util.List<String> sans;

        public static DescribeCertificatesResponseBodyCertificates build(java.util.Map<String, ?> map) throws Exception {
            DescribeCertificatesResponseBodyCertificates self = new DescribeCertificatesResponseBodyCertificates();
            return TeaModel.build(map, self);
        }

        public DescribeCertificatesResponseBodyCertificates setCertificateId(Long certificateId) {
            this.certificateId = certificateId;
            return this;
        }
        public Long getCertificateId() {
            return this.certificateId;
        }

        public DescribeCertificatesResponseBodyCertificates setCertificateName(String certificateName) {
            this.certificateName = certificateName;
            return this;
        }
        public String getCertificateName() {
            return this.certificateName;
        }

        public DescribeCertificatesResponseBodyCertificates setCommonName(String commonName) {
            this.commonName = commonName;
            return this;
        }
        public String getCommonName() {
            return this.commonName;
        }

        public DescribeCertificatesResponseBodyCertificates setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public DescribeCertificatesResponseBodyCertificates setIsUsing(Boolean isUsing) {
            this.isUsing = isUsing;
            return this;
        }
        public Boolean getIsUsing() {
            return this.isUsing;
        }

        public DescribeCertificatesResponseBodyCertificates setSans(java.util.List<String> sans) {
            this.sans = sans;
            return this;
        }
        public java.util.List<String> getSans() {
            return this.sans;
        }

    }

}
