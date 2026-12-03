// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class BatchCreateRecordsResponseBody extends TeaModel {
    /**
     * <p>The list of record creation results, including the details of successful and failed records.</p>
     */
    @NameInMap("RecordResultList")
    public BatchCreateRecordsResponseBodyRecordResultList recordResultList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2430E05E-1340-5773-B5E1-B743929F46F2</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static BatchCreateRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateRecordsResponseBody self = new BatchCreateRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchCreateRecordsResponseBody setRecordResultList(BatchCreateRecordsResponseBodyRecordResultList recordResultList) {
        this.recordResultList = recordResultList;
        return this;
    }
    public BatchCreateRecordsResponseBodyRecordResultList getRecordResultList() {
        return this.recordResultList;
    }

    public BatchCreateRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class BatchCreateRecordsResponseBodyRecordResultListFailedData extends TeaModel {
        /**
         * <p>The encryption algorithm used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to CERT and SSHFP records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Algorithm")
        public Integer algorithm;

        /**
         * <p>The public key certificate information of the record. This parameter applies to CERT, SMIMEA, and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdGFkYWxrcw==</p>
         */
        @NameInMap("Certificate")
        public String certificate;

        /**
         * <p>The public key fingerprint of the record. This parameter applies to SSHFP records.</p>
         * 
         * <strong>example:</strong>
         * <p>abcdef1234567890</p>
         */
        @NameInMap("Fingerprint")
        public String fingerprint;

        /**
         * <p>The flag of the record. It indicates the priority and processing method, and applies to CAA records.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("Flag")
        public Integer flag;

        /**
         * <p>The public key identifier of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to CERT records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("KeyTag")
        public Integer keyTag;

        /**
         * <p>The algorithm policy used by the record to match or verify certificates. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MatchingType")
        public Integer matchingType;

        /**
         * <p>The port number of the record, which is associated with SRV records. This parameter applies only to SRV records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The priority of the record. Valid values: <strong>0 to 65535</strong>. A smaller value indicates a higher priority. This parameter applies to MX, SRV, and URI records.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The type of the certificate or public key used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Selector")
        public Integer selector;

        /**
         * <p>The tag of the CAA record, which indicates its specific type and purpose, such as issue, issuewild, or iodef.</p>
         * 
         * <strong>example:</strong>
         * <p>issue</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The ID of the referenced tunnel route. This parameter is returned only for records whose origin server type is tunnel_route.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        @NameInMap("TunnelRouteId")
        public Long tunnelRouteId;

        /**
         * <p>The certificate type for a CERT record or the public key type for an SSHFP record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Type")
        public Integer type;

        /**
         * <p>The usage identifier of the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Usage")
        public Integer usage;

        /**
         * <p>The record value or partial content. This parameter is included in A/AAAA, CNAME, NS, MX, TXT, CAA, SRV, and URI records. It has different meanings in different record types:</p>
         * <ul>
         * <li><strong>A/AAAA</strong>: The target IP address. If multiple IP addresses are specified, separate them with commas (,). At least one IPv4 address is required.</li>
         * <li><strong>CNAME</strong>: The target domain name.</li>
         * <li><strong>NS</strong>: The name server of the specified domain name.</li>
         * <li><strong>MX</strong>: The domain name of the valid target mail server.</li>
         * <li><strong>TXT</strong>: The valid text character string.</li>
         * <li><strong>CAA</strong>: The domain name of the valid certificate issuing authority.</li>
         * <li><strong>SRV</strong>: The domain name of the valid target host.</li>
         * <li><strong>URI</strong>: The valid URI string.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The ID of the parent VPC tunnel for the referenced tunnel route. This parameter is populated by the server and returned only for records whose origin server type is tunnel_route.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("VpcTunnelId")
        public Long vpcTunnelId;

        /**
         * <p>The weight of the record. This parameter applies to SRV and URI records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static BatchCreateRecordsResponseBodyRecordResultListFailedData build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateRecordsResponseBodyRecordResultListFailedData self = new BatchCreateRecordsResponseBodyRecordResultListFailedData();
            return TeaModel.build(map, self);
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setAlgorithm(Integer algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public Integer getAlgorithm() {
            return this.algorithm;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setCertificate(String certificate) {
            this.certificate = certificate;
            return this;
        }
        public String getCertificate() {
            return this.certificate;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setFingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }
        public String getFingerprint() {
            return this.fingerprint;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setFlag(Integer flag) {
            this.flag = flag;
            return this;
        }
        public Integer getFlag() {
            return this.flag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setKeyTag(Integer keyTag) {
            this.keyTag = keyTag;
            return this;
        }
        public Integer getKeyTag() {
            return this.keyTag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setMatchingType(Integer matchingType) {
            this.matchingType = matchingType;
            return this;
        }
        public Integer getMatchingType() {
            return this.matchingType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setSelector(Integer selector) {
            this.selector = selector;
            return this;
        }
        public Integer getSelector() {
            return this.selector;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setUsage(Integer usage) {
            this.usage = usage;
            return this;
        }
        public Integer getUsage() {
            return this.usage;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailedData setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class BatchCreateRecordsResponseBodyRecordResultListFailed extends TeaModel {
        /**
         * <p>The business scenario for record acceleration. Valid values:</p>
         * <ul>
         * <li><strong>image_video</strong>: videos and images.</li>
         * <li><strong>api</strong>: API operations.</li>
         * <li><strong>web</strong>: web pages.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>web</p>
         */
        @NameInMap("BizName")
        public String bizName;

        /**
         * <p>The DNS information of the record, including the values and related attributes of various record types.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;value&quot;:&quot;2.2.2.2&quot;}</p>
         */
        @NameInMap("Data")
        public BatchCreateRecordsResponseBodyRecordResultListFailedData data;

        /**
         * <p>The result description.</p>
         * 
         * <strong>example:</strong>
         * <p>The record name is invalid.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The HTTP port. By default, port 80 is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>80,8080</p>
         */
        @NameInMap("HttpPorts")
        public String httpPorts;

        /**
         * <p>The HTTPS port. Port 443 is supported by default.</p>
         * 
         * <strong>example:</strong>
         * <p>443,8443</p>
         */
        @NameInMap("HttpsPorts")
        public String httpsPorts;

        /**
         * <p>Specifies whether proxy acceleration is enabled for the record. Only CNAME and A/AAAA records support proxy acceleration. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Proxy acceleration is enabled.</li>
         * <li><strong>false</strong>: Proxy acceleration is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Proxied")
        public Boolean proxied;

        /**
         * <p>The ID of the created record.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        /**
         * <p>The name of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>a.example.com</p>
         */
        @NameInMap("RecordName")
        public String recordName;

        /**
         * <p>The DNS record type, such as <strong>A/AAAA, CNAME, or TXT</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>A/AAAA</p>
         */
        @NameInMap("RecordType")
        public String recordType;

        /**
         * <p>The origin server type for CNAME records. This field is empty for other record types. Valid values:</p>
         * <ul>
         * <li><strong>OSS</strong>: OSS origin server.</li>
         * <li><strong>S3</strong>: S3 origin server.</li>
         * <li><strong>LB</strong>: Load balancing origin server.</li>
         * <li><strong>OP</strong>: Source IPAM pool origin server.</li>
         * <li><strong>Domain</strong>: Common domain name origin server.</li>
         * <li><strong>tunnel_route</strong>: Tunnel routing origin server.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The time-to-live (TTL) of the record, in seconds. A value of 1 indicates that the TTL is automatic.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("Ttl")
        public Integer ttl;

        public static BatchCreateRecordsResponseBodyRecordResultListFailed build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateRecordsResponseBodyRecordResultListFailed self = new BatchCreateRecordsResponseBodyRecordResultListFailed();
            return TeaModel.build(map, self);
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setBizName(String bizName) {
            this.bizName = bizName;
            return this;
        }
        public String getBizName() {
            return this.bizName;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setData(BatchCreateRecordsResponseBodyRecordResultListFailedData data) {
            this.data = data;
            return this;
        }
        public BatchCreateRecordsResponseBodyRecordResultListFailedData getData() {
            return this.data;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setHttpPorts(String httpPorts) {
            this.httpPorts = httpPorts;
            return this;
        }
        public String getHttpPorts() {
            return this.httpPorts;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setHttpsPorts(String httpsPorts) {
            this.httpsPorts = httpsPorts;
            return this;
        }
        public String getHttpsPorts() {
            return this.httpsPorts;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setProxied(Boolean proxied) {
            this.proxied = proxied;
            return this;
        }
        public Boolean getProxied() {
            return this.proxied;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setRecordType(String recordType) {
            this.recordType = recordType;
            return this;
        }
        public String getRecordType() {
            return this.recordType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListFailed setTtl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }
        public Integer getTtl() {
            return this.ttl;
        }

    }

    public static class BatchCreateRecordsResponseBodyRecordResultListSuccessData extends TeaModel {
        /**
         * <p>The encryption algorithm used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to CERT and SSHFP records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Algorithm")
        public Integer algorithm;

        /**
         * <p>The public key certificate information of the record. This parameter applies to CERT, SMIMEA, and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdGFkYWxrcw==</p>
         */
        @NameInMap("Certificate")
        public String certificate;

        /**
         * <p>The public key fingerprint of the record. This parameter applies to SSHFP records.</p>
         * 
         * <strong>example:</strong>
         * <p>abcdef1234567890</p>
         */
        @NameInMap("Fingerprint")
        public String fingerprint;

        /**
         * <p>The flag of the record. It indicates the priority and processing method, and applies to CAA records.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("Flag")
        public Integer flag;

        /**
         * <p>The public key identifier of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to CERT records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("KeyTag")
        public Integer keyTag;

        /**
         * <p>The algorithm policy used by the record to match or verify certificates. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MatchingType")
        public Integer matchingType;

        /**
         * <p>The port of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies only to SRV records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The priority of the record. Valid values: <strong>0 to 65535</strong>. A smaller value indicates a higher priority. This parameter applies to MX, SRV, and URI records.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The type of the certificate or public key used by the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Selector")
        public Integer selector;

        /**
         * <p>The tag of the CAA record, which indicates its specific type and purpose, such as issue, issuewild, or iodef.</p>
         * 
         * <strong>example:</strong>
         * <p>issue</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The ID of the referenced tunnel route. This parameter is returned only for records whose origin server type is tunnel_route.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567891</p>
         */
        @NameInMap("TunnelRouteId")
        public Long tunnelRouteId;

        /**
         * <p>The certificate type for a CERT record or the public key type for an SSHFP record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Type")
        public Integer type;

        /**
         * <p>The usage identifier of the record. Valid values: <strong>0</strong> to <strong>255</strong>. This parameter applies to SMIMEA and TLSA records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Usage")
        public Integer usage;

        /**
         * <p>The record value or partial content. This parameter is included in A/AAAA, CNAME, NS, MX, TXT, CAA, SRV, and URI records. It has different meanings in different record types:</p>
         * <ul>
         * <li><strong>A/AAAA</strong>: The IP address. If multiple IP addresses are specified, separate them with commas (,). At least one IPv4 address is required.</li>
         * <li><strong>CNAME</strong>: The target domain name.</li>
         * <li><strong>NS</strong>: The name server of the specified domain name.</li>
         * <li><strong>MX</strong>: The domain name of the valid target mail server.</li>
         * <li><strong>TXT</strong>: The valid text character string.</li>
         * <li><strong>CAA</strong>: The domain name of the valid certificate issuing authority.</li>
         * <li><strong>SRV</strong>: The domain name of the valid target host.</li>
         * <li><strong>URI</strong>: The valid URI string.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The ID of the parent VPC tunnel for the referenced tunnel route. This parameter is populated by the server and returned only for records whose origin server type is tunnel_route.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("VpcTunnelId")
        public Long vpcTunnelId;

        /**
         * <p>The weight of the record. Valid values: <strong>0</strong> to <strong>65535</strong>. This parameter applies to SRV and URI records.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Weight")
        public Integer weight;

        public static BatchCreateRecordsResponseBodyRecordResultListSuccessData build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateRecordsResponseBodyRecordResultListSuccessData self = new BatchCreateRecordsResponseBodyRecordResultListSuccessData();
            return TeaModel.build(map, self);
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setAlgorithm(Integer algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public Integer getAlgorithm() {
            return this.algorithm;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setCertificate(String certificate) {
            this.certificate = certificate;
            return this;
        }
        public String getCertificate() {
            return this.certificate;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setFingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }
        public String getFingerprint() {
            return this.fingerprint;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setFlag(Integer flag) {
            this.flag = flag;
            return this;
        }
        public Integer getFlag() {
            return this.flag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setKeyTag(Integer keyTag) {
            this.keyTag = keyTag;
            return this;
        }
        public Integer getKeyTag() {
            return this.keyTag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setMatchingType(Integer matchingType) {
            this.matchingType = matchingType;
            return this;
        }
        public Integer getMatchingType() {
            return this.matchingType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setSelector(Integer selector) {
            this.selector = selector;
            return this;
        }
        public Integer getSelector() {
            return this.selector;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setTunnelRouteId(Long tunnelRouteId) {
            this.tunnelRouteId = tunnelRouteId;
            return this;
        }
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setUsage(Integer usage) {
            this.usage = usage;
            return this;
        }
        public Integer getUsage() {
            return this.usage;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setVpcTunnelId(Long vpcTunnelId) {
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccessData setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class BatchCreateRecordsResponseBodyRecordResultListSuccess extends TeaModel {
        /**
         * <p>The business scenario for record acceleration. Valid values:</p>
         * <ul>
         * <li><strong>image_video</strong>: videos and images.</li>
         * <li><strong>api</strong>: API operations.</li>
         * <li><strong>web</strong>: web pages.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>web</p>
         */
        @NameInMap("BizName")
        public String bizName;

        /**
         * <p>The DNS information of the record.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;value&quot;:&quot;1.1.1.1&quot;}</p>
         */
        @NameInMap("Data")
        public BatchCreateRecordsResponseBodyRecordResultListSuccessData data;

        /**
         * <p>The description of the creation result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The HTTP port. By default, port 80 is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>80,8080</p>
         */
        @NameInMap("HttpPorts")
        public String httpPorts;

        /**
         * <p>The HTTPS port. Port 443 is supported by default.</p>
         * 
         * <strong>example:</strong>
         * <p>443,8443</p>
         */
        @NameInMap("HttpsPorts")
        public String httpsPorts;

        /**
         * <p>Specifies whether to enable proxy acceleration for the record. Only CNAME and A/AAAA records support proxy acceleration. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables proxy acceleration.</li>
         * <li><strong>false</strong>: disables proxy acceleration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Proxied")
        public Boolean proxied;

        /**
         * <p>The record ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        /**
         * <p>The name of the record.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        @NameInMap("RecordName")
        public String recordName;

        /**
         * <p>The DNS record type, such as <strong>A/AAAA, CNAME, or TXT</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>A/AAAA</p>
         */
        @NameInMap("RecordType")
        public String recordType;

        /**
         * <p>The origin server type for CNAME records. This field is empty for other record types. Valid values:</p>
         * <ul>
         * <li><strong>OSS</strong>: OSS origin server.</li>
         * <li><strong>S3</strong>: S3 origin server.</li>
         * <li><strong>LB</strong>: Load balancing origin server.</li>
         * <li><strong>OP</strong>: Source IPAM pool origin server.</li>
         * <li><strong>Domain</strong>: Common domain name origin server.</li>
         * <li><strong>tunnel_route</strong>: Tunnel routing origin server.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The time-to-live (TTL) of the record, in seconds. A value of 1 indicates that the TTL is automatic.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("Ttl")
        public Integer ttl;

        public static BatchCreateRecordsResponseBodyRecordResultListSuccess build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateRecordsResponseBodyRecordResultListSuccess self = new BatchCreateRecordsResponseBodyRecordResultListSuccess();
            return TeaModel.build(map, self);
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setBizName(String bizName) {
            this.bizName = bizName;
            return this;
        }
        public String getBizName() {
            return this.bizName;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setData(BatchCreateRecordsResponseBodyRecordResultListSuccessData data) {
            this.data = data;
            return this;
        }
        public BatchCreateRecordsResponseBodyRecordResultListSuccessData getData() {
            return this.data;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setHttpPorts(String httpPorts) {
            this.httpPorts = httpPorts;
            return this;
        }
        public String getHttpPorts() {
            return this.httpPorts;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setHttpsPorts(String httpsPorts) {
            this.httpsPorts = httpsPorts;
            return this;
        }
        public String getHttpsPorts() {
            return this.httpsPorts;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setProxied(Boolean proxied) {
            this.proxied = proxied;
            return this;
        }
        public Boolean getProxied() {
            return this.proxied;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setRecordName(String recordName) {
            this.recordName = recordName;
            return this;
        }
        public String getRecordName() {
            return this.recordName;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setRecordType(String recordType) {
            this.recordType = recordType;
            return this;
        }
        public String getRecordType() {
            return this.recordType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public BatchCreateRecordsResponseBodyRecordResultListSuccess setTtl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }
        public Integer getTtl() {
            return this.ttl;
        }

    }

    public static class BatchCreateRecordsResponseBodyRecordResultList extends TeaModel {
        /**
         * <p>The list of records that failed to be created. If the validation of the tunnel route origin server fails, the Description element returns VpcTunnel.FeatureNotEnabled, Record.TunnelRouteNotFound, Record.TunnelRouteStatusInvalid, or Record.TunnelRouteRegionUnmapped.</p>
         */
        @NameInMap("Failed")
        public java.util.List<BatchCreateRecordsResponseBodyRecordResultListFailed> failed;

        /**
         * <p>The list of successful records.</p>
         */
        @NameInMap("Success")
        public java.util.List<BatchCreateRecordsResponseBodyRecordResultListSuccess> success;

        /**
         * <p>The total number of records in the creation operation.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static BatchCreateRecordsResponseBodyRecordResultList build(java.util.Map<String, ?> map) throws Exception {
            BatchCreateRecordsResponseBodyRecordResultList self = new BatchCreateRecordsResponseBodyRecordResultList();
            return TeaModel.build(map, self);
        }

        public BatchCreateRecordsResponseBodyRecordResultList setFailed(java.util.List<BatchCreateRecordsResponseBodyRecordResultListFailed> failed) {
            this.failed = failed;
            return this;
        }
        public java.util.List<BatchCreateRecordsResponseBodyRecordResultListFailed> getFailed() {
            return this.failed;
        }

        public BatchCreateRecordsResponseBodyRecordResultList setSuccess(java.util.List<BatchCreateRecordsResponseBodyRecordResultListSuccess> success) {
            this.success = success;
            return this;
        }
        public java.util.List<BatchCreateRecordsResponseBodyRecordResultListSuccess> getSuccess() {
            return this.success;
        }

        public BatchCreateRecordsResponseBodyRecordResultList setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
