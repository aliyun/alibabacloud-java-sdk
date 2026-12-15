// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListCnameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public java.util.List<ListCnameResponseBody> body;

    public static ListCnameResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCnameResponse self = new ListCnameResponse();
        return TeaModel.build(map, self);
    }

    public ListCnameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCnameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCnameResponse setBody(java.util.List<ListCnameResponseBody> body) {
        this.body = body;
        return this;
    }
    public java.util.List<ListCnameResponseBody> getBody() {
        return this.body;
    }

    public static class ListCnameResponseBodyCertificate extends TeaModel {
        /**
         * <p>The certificate source type. Valid values:</p>
         * <ul>
         * <li><code>CAS</code>: Alibaba Cloud Certificate Management Service.</li>
         * <li><code>Upload</code>: Manually uploaded by using OpenAPI.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CAS</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The unique identifier of the certificate in Alibaba Cloud Certificate Management Service. This field is returned only when certificate.type is set to CAS.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-cn-hangzhou</p>
         */
        @NameInMap("certIdentifier")
        public String certIdentifier;

        /**
         * <p>The status of the hosted certificate. Valid values:</p>
         * <ul>
         * <li><code>Enabled</code>: Enabled.</li>
         * <li><code>Disabled</code>: Disabled.</li>
         * <li><code>Review</code>: Under review.</li>
         * <li><code>Unknown</code>: Unknown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The time when the certificate was hosted for the current custom domain name. The value is a string in GMT format.</p>
         * 
         * <strong>example:</strong>
         * <p>Tue, 08 Dec 2026 04:10:00 GMT</p>
         */
        @NameInMap("creationDate")
        public String creationDate;

        /**
         * <p>The certificate fingerprint. The value is a colon-separated uppercase hexadecimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>8C:CD:27:71:22:62:CF:0A:22:3A:2B:14:22:19:9C:19:AF:6A:5F:FE</p>
         */
        @NameInMap("fingerprint")
        public String fingerprint;

        /**
         * <p>The start time of the certificate validity period. The value is a string in GMT format.</p>
         * 
         * <strong>example:</strong>
         * <p>Mar 7 00:00:00 2026 GMT</p>
         */
        @NameInMap("validStartDate")
        public String validStartDate;

        /**
         * <p>The end time of the certificate validity period. The value is a string in GMT format.</p>
         * 
         * <strong>example:</strong>
         * <p>Mar 7 23:59:59 2027 GMT</p>
         */
        @NameInMap("validEndDate")
        public String validEndDate;

        public static ListCnameResponseBodyCertificate build(java.util.Map<String, ?> map) throws Exception {
            ListCnameResponseBodyCertificate self = new ListCnameResponseBodyCertificate();
            return TeaModel.build(map, self);
        }

        public ListCnameResponseBodyCertificate setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListCnameResponseBodyCertificate setCertIdentifier(String certIdentifier) {
            this.certIdentifier = certIdentifier;
            return this;
        }
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        public ListCnameResponseBodyCertificate setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCnameResponseBodyCertificate setCreationDate(String creationDate) {
            this.creationDate = creationDate;
            return this;
        }
        public String getCreationDate() {
            return this.creationDate;
        }

        public ListCnameResponseBodyCertificate setFingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }
        public String getFingerprint() {
            return this.fingerprint;
        }

        public ListCnameResponseBodyCertificate setValidStartDate(String validStartDate) {
            this.validStartDate = validStartDate;
            return this;
        }
        public String getValidStartDate() {
            return this.validStartDate;
        }

        public ListCnameResponseBodyCertificate setValidEndDate(String validEndDate) {
            this.validEndDate = validEndDate;
            return this;
        }
        public String getValidEndDate() {
            return this.validEndDate;
        }

    }

    public static class ListCnameResponseBody extends TeaModel {
        /**
         * <p>The bound custom domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>logs.example.com</p>
         */
        @NameInMap("domain")
        public String domain;

        /**
         * <p>The last modification time of the custom domain name configuration. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796702400</p>
         */
        @NameInMap("lastModified")
        public Long lastModified;

        /**
         * <p>The domain name binding status. Valid values:</p>
         * <ul>
         * <li><code>Enabled</code>: Enabled.</li>
         * <li><code>Disabled</code>: Disabled.</li>
         * <li><code>Blocked</code>: Blocked.</li>
         * <li><code>Forbidden</code>: Forbidden.</li>
         * <li><code>Unknown</code>: Unknown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The metadata object of the hosted HTTPS certificate. This field is not returned if no HTTPS certificate is hosted for the domain name.</p>
         */
        @NameInMap("certificate")
        public ListCnameResponseBodyCertificate certificate;

        public static ListCnameResponseBody build(java.util.Map<String, ?> map) throws Exception {
            ListCnameResponseBody self = new ListCnameResponseBody();
            return TeaModel.build(map, self);
        }

        public ListCnameResponseBody setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public ListCnameResponseBody setLastModified(Long lastModified) {
            this.lastModified = lastModified;
            return this;
        }
        public Long getLastModified() {
            return this.lastModified;
        }

        public ListCnameResponseBody setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCnameResponseBody setCertificate(ListCnameResponseBodyCertificate certificate) {
            this.certificate = certificate;
            return this;
        }
        public ListCnameResponseBodyCertificate getCertificate() {
            return this.certificate;
        }

    }

}
