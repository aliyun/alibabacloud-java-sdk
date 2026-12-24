// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserInvitationCodesRequest extends TeaModel {
    /**
     * <p>Filters by enterprise AD domain name (applicable only to AD accounts). If this parameter is not specified, no filtering is performed.</p>
     * 
     * <strong>example:</strong>
     * <p>corp.example.com</p>
     */
    @NameInMap("AdDomain")
    public String adDomain;

    /**
     * <p>The user logon name. Queries all matching records of the user by exact match of the logon name.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The user-specific eight-digit management invitation code. Exact match is performed as a string, and leading zeros are retained.</p>
     * 
     * <strong>example:</strong>
     * <p>01234567</p>
     */
    @NameInMap("InvitationCode")
    public String invitationCode;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies the keyword for exact matching of the invitation code or the user logon name EndUserId. Leading and trailing whitespaces are removed.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("SearchKeyword")
    public String searchKeyword;

    /**
     * <p>Filters by usage status. ACTIVE indicates that the binding is not completed, and USED indicates that the binding is completed. To determine whether the code has expired, read Expired.</p>
     * 
     * <strong>example:</strong>
     * <p>USED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Filters by the ID of the terminal group to which the invitation code belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    /**
     * <p>The display name used to search for the user. If no matching user is found, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Xiaoyun</p>
     */
    @NameInMap("UserName")
    public String userName;

    /**
     * <p>Filters by account type. Valid values: SIMPLE (convenience account) and AD (enterprise AD domain account). If this parameter is not specified, no filtering is performed.</p>
     * 
     * <strong>example:</strong>
     * <p>AD</p>
     */
    @NameInMap("UserType")
    public String userType;

    public static ListUserInvitationCodesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUserInvitationCodesRequest self = new ListUserInvitationCodesRequest();
        return TeaModel.build(map, self);
    }

    public ListUserInvitationCodesRequest setAdDomain(String adDomain) {
        this.adDomain = adDomain;
        return this;
    }
    public String getAdDomain() {
        return this.adDomain;
    }

    public ListUserInvitationCodesRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public ListUserInvitationCodesRequest setInvitationCode(String invitationCode) {
        this.invitationCode = invitationCode;
        return this;
    }
    public String getInvitationCode() {
        return this.invitationCode;
    }

    public ListUserInvitationCodesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListUserInvitationCodesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListUserInvitationCodesRequest setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
        return this;
    }
    public String getSearchKeyword() {
        return this.searchKeyword;
    }

    public ListUserInvitationCodesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListUserInvitationCodesRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    public ListUserInvitationCodesRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }
    public String getUserName() {
        return this.userName;
    }

    public ListUserInvitationCodesRequest setUserType(String userType) {
        this.userType = userType;
        return this;
    }
    public String getUserType() {
        return this.userType;
    }

}
