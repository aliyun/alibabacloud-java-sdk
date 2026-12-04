// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListStorageAccessPointsRequest extends TeaModel {
    /**
     * <p>Performs a case-insensitive inclusion match on the NAS Description (the display name of the access point) or AccessPointId. A match on either field is sufficient. Leading and trailing whitespace is removed. If the parameter is omitted or empty, no filtering is applied. The results are filtered before pagination. TotalCount represents the total number of matched items.</p>
     * 
     * <strong>example:</strong>
     * <p>data</p>
     */
    @NameInMap("AccessPointName")
    public String accessPointName;

    /**
     * <p>Initially supports BMCPFS file systems. Pass the actual file system ID. Do not pass a mount domain name or URI.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bmcpfs-290tacda0jlotrqhssi</p>
     */
    @NameInMap("FileSystemId")
    public String fileSystemId;

    /**
     * <p>Valid values: 1 to 2147483647. Default value: 1. If pagination parameters are omitted, the first page is returned with 100 entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The specific ARN of the role under the current authenticated account. Wildcards are not allowed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1042612830144667:role/cpfs-ap-root-role</p>
     */
    @NameInMap("RoleArn")
    public String roleArn;

    public static ListStorageAccessPointsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListStorageAccessPointsRequest self = new ListStorageAccessPointsRequest();
        return TeaModel.build(map, self);
    }

    public ListStorageAccessPointsRequest setAccessPointName(String accessPointName) {
        this.accessPointName = accessPointName;
        return this;
    }
    public String getAccessPointName() {
        return this.accessPointName;
    }

    public ListStorageAccessPointsRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public ListStorageAccessPointsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListStorageAccessPointsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListStorageAccessPointsRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

}
