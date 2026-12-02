// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class CreateBackendReportRequest extends TeaModel {
    /**
     * <p>The report expiration time. It is a UNIX timestamp in seconds. Required when ValidityType is set to FixedTime or not specified, and must be later than the current time. Do not specify this parameter or set it to 0 when ValidityType is set to Permanent.</p>
     * 
     * <strong>example:</strong>
     * <p>1788192000</p>
     */
    @NameInMap("EndTimestamp")
    public Long endTimestamp;

    /**
     * <p>The report policy type. Valid values:</p>
     * <ul>
     * <li>PrivateAccessBlock: private network access</li>
     * <li>DomainWhitelist: domain name whitelist</li>
     * <li>DomainBlacklist: domain name blacklist</li>
     * <li>SoftwareBlock: software blocking</li>
     * <li>DlpSend: outbound file transfer</li>
     * <li>PeripheralBlock: peripheral device control</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PrivateAccessBlock</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    /**
     * <p>The reason for the report. The value must be 1 to 1,024 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Temporary project access</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The list of report objects in flat serialization format. Supports 1 to 100 report objects of the same policy type. The object fields must match the PolicyType.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ReportObjects")
    public java.util.List<CreateBackendReportRequestReportObjects> reportObjects;

    /**
     * <p>The list of reported users in flat serialization format. Supports 1 to 100 users. Only specific SASE users under the current Alibaba Cloud account are supported. The product of the number of deduplicated users and the number of report objects cannot exceed 100.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Targets")
    public java.util.List<CreateBackendReportRequestTargets> targets;

    /**
     * <p>The validity duration type. If not specified, the default value is FixedTime. Valid values:</p>
     * <ul>
     * <li>FixedTime: expires at a specified time</li>
     * <li>Permanent: valid permanently</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FixedTime</p>
     */
    @NameInMap("ValidityType")
    public String validityType;

    public static CreateBackendReportRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBackendReportRequest self = new CreateBackendReportRequest();
        return TeaModel.build(map, self);
    }

    public CreateBackendReportRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public CreateBackendReportRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public CreateBackendReportRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public CreateBackendReportRequest setReportObjects(java.util.List<CreateBackendReportRequestReportObjects> reportObjects) {
        this.reportObjects = reportObjects;
        return this;
    }
    public java.util.List<CreateBackendReportRequestReportObjects> getReportObjects() {
        return this.reportObjects;
    }

    public CreateBackendReportRequest setTargets(java.util.List<CreateBackendReportRequestTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<CreateBackendReportRequestTargets> getTargets() {
        return this.targets;
    }

    public CreateBackendReportRequest setValidityType(String validityType) {
        this.validityType = validityType;
        return this;
    }
    public String getValidityType() {
        return this.validityType;
    }

    public static class CreateBackendReportRequestReportObjects extends TeaModel {
        /**
         * <p>The private network application ID. Required when PolicyType is set to PrivateAccessBlock. You can call ListPrivateAccessApplications to query the ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-app-****************1234</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        /**
         * <p>The full outbound file transfer channel ID. Required when PolicyType is set to DlpSend and Scope is set to FileChannel or Channel. Retain the full built-in or custom channel ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1</p>
         */
        @NameInMap("ChannelId")
        public String channelId;

        /**
         * <p>The endpoint operating system. Required when PolicyType is set to PeripheralBlock. Valid values:</p>
         * <ul>
         * <li>windows: Windows</li>
         * <li>macOS: macOS</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>windows</p>
         */
        @NameInMap("DevType")
        public String devType;

        /**
         * <p>The peripheral channel. Required when PolicyType is set to PeripheralBlock. Windows supports usbStorage, printer, mobile, cardReader, cdrom, and bluetooth. macOS supports usbStorage, airDrop, mobile, and bluetooth.</p>
         * 
         * <strong>example:</strong>
         * <p>usbStorage</p>
         */
        @NameInMap("DeviceType")
        public String deviceType;

        /**
         * <p>The MD5 hash of the file. Required when PolicyType is set to DlpSend. The value must be a 32-character hexadecimal string and is case-insensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>c936226c4745125b5786527d205a****</p>
         */
        @NameInMap("FileMd5")
        public String fileMd5;

        /**
         * <p>The report domain name. Required when PolicyType is set to DomainWhitelist or DomainBlacklist. Supports regular domain names or wildcard domain names starting with *. Protocols, ports, and paths are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>*.example.com</p>
         */
        @NameInMap("ReportDomain")
        public String reportDomain;

        /**
         * <p>The report granularity for peripheral devices. Required when PolicyType is set to PeripheralBlock. Currently, only Channel is supported, which indicates reporting by peripheral channel.</p>
         * 
         * <strong>example:</strong>
         * <p>Channel</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The blocked software ID. Required when PolicyType is set to SoftwareBlock.</p>
         * 
         * <strong>example:</strong>
         * <p>swb-c717ee516145****</p>
         */
        @NameInMap("SoftwareId")
        public String softwareId;

        public static CreateBackendReportRequestReportObjects build(java.util.Map<String, ?> map) throws Exception {
            CreateBackendReportRequestReportObjects self = new CreateBackendReportRequestReportObjects();
            return TeaModel.build(map, self);
        }

        public CreateBackendReportRequestReportObjects setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public CreateBackendReportRequestReportObjects setChannelId(String channelId) {
            this.channelId = channelId;
            return this;
        }
        public String getChannelId() {
            return this.channelId;
        }

        public CreateBackendReportRequestReportObjects setDevType(String devType) {
            this.devType = devType;
            return this;
        }
        public String getDevType() {
            return this.devType;
        }

        public CreateBackendReportRequestReportObjects setDeviceType(String deviceType) {
            this.deviceType = deviceType;
            return this;
        }
        public String getDeviceType() {
            return this.deviceType;
        }

        public CreateBackendReportRequestReportObjects setFileMd5(String fileMd5) {
            this.fileMd5 = fileMd5;
            return this;
        }
        public String getFileMd5() {
            return this.fileMd5;
        }

        public CreateBackendReportRequestReportObjects setReportDomain(String reportDomain) {
            this.reportDomain = reportDomain;
            return this;
        }
        public String getReportDomain() {
            return this.reportDomain;
        }

        public CreateBackendReportRequestReportObjects setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public CreateBackendReportRequestReportObjects setSoftwareId(String softwareId) {
            this.softwareId = softwareId;
            return this;
        }
        public String getSoftwareId() {
            return this.softwareId;
        }

    }

    public static class CreateBackendReportRequestTargets extends TeaModel {
        /**
         * <p>The SASE user ID. You can call ListUsers to query the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>su_8548af20c3b30e931e75cd847a4c****</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static CreateBackendReportRequestTargets build(java.util.Map<String, ?> map) throws Exception {
            CreateBackendReportRequestTargets self = new CreateBackendReportRequestTargets();
            return TeaModel.build(map, self);
        }

        public CreateBackendReportRequestTargets setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

}
