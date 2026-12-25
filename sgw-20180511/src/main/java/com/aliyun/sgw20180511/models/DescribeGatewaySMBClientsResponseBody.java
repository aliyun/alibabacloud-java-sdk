// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewaySMBClientsResponseBody extends TeaModel {
    @NameInMap("ClientInfoList")
    public DescribeGatewaySMBClientsResponseBodyClientInfoList clientInfoList;

    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The request result description.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>89398CFB-4EB6-4C7E-BB3C-EF213A***</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><p>true: Successful.</p>
     * </li>
     * <li><p>false: Failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of SMB clients.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeGatewaySMBClientsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewaySMBClientsResponseBody self = new DescribeGatewaySMBClientsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewaySMBClientsResponseBody setClientInfoList(DescribeGatewaySMBClientsResponseBodyClientInfoList clientInfoList) {
        this.clientInfoList = clientInfoList;
        return this;
    }
    public DescribeGatewaySMBClientsResponseBodyClientInfoList getClientInfoList() {
        return this.clientInfoList;
    }

    public DescribeGatewaySMBClientsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewaySMBClientsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewaySMBClientsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeGatewaySMBClientsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeGatewaySMBClientsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewaySMBClientsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeGatewaySMBClientsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo extends TeaModel {
        @NameInMap("ClientIpAddr")
        public String clientIpAddr;

        @NameInMap("Group")
        public String group;

        @NameInMap("ProtocolVersion")
        public String protocolVersion;

        @NameInMap("Signing")
        public String signing;

        @NameInMap("Username")
        public String username;

        public static DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo self = new DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo();
            return TeaModel.build(map, self);
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo setClientIpAddr(String clientIpAddr) {
            this.clientIpAddr = clientIpAddr;
            return this;
        }
        public String getClientIpAddr() {
            return this.clientIpAddr;
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo setSigning(String signing) {
            this.signing = signing;
            return this;
        }
        public String getSigning() {
            return this.signing;
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class DescribeGatewaySMBClientsResponseBodyClientInfoList extends TeaModel {
        @NameInMap("ClientInfo")
        public java.util.List<DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo> clientInfo;

        public static DescribeGatewaySMBClientsResponseBodyClientInfoList build(java.util.Map<String, ?> map) throws Exception {
            DescribeGatewaySMBClientsResponseBodyClientInfoList self = new DescribeGatewaySMBClientsResponseBodyClientInfoList();
            return TeaModel.build(map, self);
        }

        public DescribeGatewaySMBClientsResponseBodyClientInfoList setClientInfo(java.util.List<DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo> clientInfo) {
            this.clientInfo = clientInfo;
            return this;
        }
        public java.util.List<DescribeGatewaySMBClientsResponseBodyClientInfoListClientInfo> getClientInfo() {
            return this.clientInfo;
        }

    }

}
