// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class ListDatabaseAccessPointResponseBody extends TeaModel {
    /**
     * <p>The access denial details.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public ListDatabaseAccessPointResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The list of database access points.</p>
     */
    @NameInMap("DbInstanceAccessPointList")
    public java.util.List<ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList> dbInstanceAccessPointList;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Gateway exception, please launch local dg first</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>C9ADD2AA-27E3-5D62-A676-092EDC5303C1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.                                </li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static ListDatabaseAccessPointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDatabaseAccessPointResponseBody self = new ListDatabaseAccessPointResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDatabaseAccessPointResponseBody setAccessDeniedDetail(ListDatabaseAccessPointResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public ListDatabaseAccessPointResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public ListDatabaseAccessPointResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListDatabaseAccessPointResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListDatabaseAccessPointResponseBody setDbInstanceAccessPointList(java.util.List<ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList> dbInstanceAccessPointList) {
        this.dbInstanceAccessPointList = dbInstanceAccessPointList;
        return this;
    }
    public java.util.List<ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList> getDbInstanceAccessPointList() {
        return this.dbInstanceAccessPointList;
    }

    public ListDatabaseAccessPointResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListDatabaseAccessPointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDatabaseAccessPointResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class ListDatabaseAccessPointResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The name of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>dms-dg:ListDatabaseAccessPoint</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The identity used for authentication in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>23894333884425****</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The ID of the principal owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1218522260143***</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The principal type.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded complete diagnostic information.</p>
         * 
         * <strong>example:</strong>
         * <p>AQFpaFA9aWhQPUVGNTY4MDU3LTE1OEQtMzYwMi05RkM5LUM0MEJGRjA4RkExOQ==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The cause of the authentication failure.</p>
         * 
         * <strong>example:</strong>
         * <p>ExplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The type of the policy that caused the authentication failure.</p>
         * 
         * <strong>example:</strong>
         * <p>COST_OPTIMIZED</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static ListDatabaseAccessPointResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            ListDatabaseAccessPointResponseBodyAccessDeniedDetail self = new ListDatabaseAccessPointResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public ListDatabaseAccessPointResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList extends TeaModel {
        /**
         * <p>The IP address of the access point.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0</p>
         */
        @NameInMap("AccessAddr")
        public String accessAddr;

        /**
         * <p>The port of the access point.</p>
         * 
         * <strong>example:</strong>
         * <p>33306</p>
         */
        @NameInMap("AccessPort")
        public Integer accessPort;

        /**
         * <p>The database instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-db-n2a285spnpy3****</p>
         */
        @NameInMap("DbInstanceId")
        public String dbInstanceId;

        /**
         * <p>The time when the gateway was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1678342804000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The modification time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1678342804000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-nmz841r7b681****</p>
         */
        @NameInMap("RouterId")
        public String routerId;

        /**
         * <p>The zone ID of the access point.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-j</p>
         */
        @NameInMap("VpcAzoneId")
        public String vpcAzoneId;

        /**
         * <p>The ID of the VPC where the access point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-2ze0612ts436tn0sh****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The ID of the vSwitch where the access point is located.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-8vbgi74rgel72rax4****</p>
         */
        @NameInMap("VswitchId")
        public String vswitchId;

        public static ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList build(java.util.Map<String, ?> map) throws Exception {
            ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList self = new ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList();
            return TeaModel.build(map, self);
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setAccessAddr(String accessAddr) {
            this.accessAddr = accessAddr;
            return this;
        }
        public String getAccessAddr() {
            return this.accessAddr;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setAccessPort(Integer accessPort) {
            this.accessPort = accessPort;
            return this;
        }
        public Integer getAccessPort() {
            return this.accessPort;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setDbInstanceId(String dbInstanceId) {
            this.dbInstanceId = dbInstanceId;
            return this;
        }
        public String getDbInstanceId() {
            return this.dbInstanceId;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setRouterId(String routerId) {
            this.routerId = routerId;
            return this;
        }
        public String getRouterId() {
            return this.routerId;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setVpcAzoneId(String vpcAzoneId) {
            this.vpcAzoneId = vpcAzoneId;
            return this;
        }
        public String getVpcAzoneId() {
            return this.vpcAzoneId;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListDatabaseAccessPointResponseBodyDbInstanceAccessPointList setVswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }
        public String getVswitchId() {
            return this.vswitchId;
        }

    }

}
