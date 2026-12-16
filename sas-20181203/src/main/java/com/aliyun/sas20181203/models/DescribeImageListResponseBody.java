// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageListResponseBody extends TeaModel {
    /**
     * <p>The list of image assets. Each item represents an image record.</p>
     */
    @NameInMap("ImageList")
    public java.util.List<DescribeImageListResponseBodyImageList> imageList;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public DescribeImageListResponseBodyPageInfo pageInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>BC3B0DAE-CC0E-59E9-9383-6F060F22****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeImageListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageListResponseBody self = new DescribeImageListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeImageListResponseBody setImageList(java.util.List<DescribeImageListResponseBodyImageList> imageList) {
        this.imageList = imageList;
        return this;
    }
    public java.util.List<DescribeImageListResponseBodyImageList> getImageList() {
        return this.imageList;
    }

    public DescribeImageListResponseBody setPageInfo(DescribeImageListResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public DescribeImageListResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DescribeImageListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeImageListResponseBodyImageList extends TeaModel {
        /**
         * <p>The number of alerts for the image.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("AlarmCount")
        public Integer alarmCount;

        /**
         * <p>The alert status of the image. Valid values:</p>
         * <ul>
         * <li><strong>YES</strong>: Alerts exist.</li>
         * <li><strong>NO</strong>: No alerts exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>YES</p>
         */
        @NameInMap("AlarmStatus")
        public String alarmStatus;

        /**
         * <p>The SHA-256 value of the image digest.</p>
         * 
         * <strong>example:</strong>
         * <p>a3521b04dfdd1361a24be6263f2983cf12ba910989f4d9f7324da7e1e89f****</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>The network access endpoint information of the Container Registry Enterprise Edition instance. This parameter is empty for instances other than Container Registry Enterprise Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-x7</p>
         */
        @NameInMap("Endpoints")
        public String endpoints;

        /**
         * <p>The time when the image was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1636962328000</p>
         */
        @NameInMap("ImageCreate")
        public Long imageCreate;

        /**
         * <p>The ID of the image returned by the image repository service. If the ID cannot be obtained, the value is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>bb0175afea16138815a8900adeeb0315d88a83a2376eeffa14db1d693a15****</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The size of the image. The value is the original size returned by the image repository service without unit conversion. If the size cannot be obtained, the value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>157408623</p>
         */
        @NameInMap("ImageSize")
        public Long imageSize;

        /**
         * <p>The time when the image was updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1636974116000</p>
         */
        @NameInMap("ImageUpdate")
        public Long imageUpdate;

        /**
         * <p>Instance ID of the instance to which the image belongs. For Container Registry, this is instance ID of the Container Registry Enterprise Edition or Default Edition instance. For third-party registries, this is instance ID of the configuration record for the third-party private image repository.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-a595qp31knh9****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region ID of the image instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The name of the image repository.</p>
         * 
         * <strong>example:</strong>
         * <p>opa-test</p>
         */
        @NameInMap("RepoName")
        public String repoName;

        /**
         * <p>The namespace of the image repository.</p>
         * 
         * <strong>example:</strong>
         * <p>libssh2</p>
         */
        @NameInMap("RepoNamespace")
        public String repoNamespace;

        /**
         * <p>The type of the image repository. Valid values:</p>
         * <ul>
         * <li><strong>PRIVATE</strong>: Private repository.</li>
         * <li><strong>PUBLIC</strong>: Public repository.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRIVATE</p>
         */
        @NameInMap("RepoType")
        public String repoType;

        /**
         * <p>The risk status of the image. Valid values:</p>
         * <ul>
         * <li><strong>YES</strong>: Risks exist.</li>
         * <li><strong>NO</strong>: No risks exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>YES</p>
         */
        @NameInMap("RiskStatus")
        public String riskStatus;

        /**
         * <p>The status of the image returned by the image repository service, such as NORMAL.</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The tag of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("Tag")
        public String tag;

        /**
         * <p>The unique identifier of the image. The value is a 32-character hexadecimal string generated by using the MD5 algorithm to hash the regionId, instanceId, repoId, tag, and digest parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>f58681174f944623345379e23b7b****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The number of vulnerabilities in the image.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("VulCount")
        public Integer vulCount;

        /**
         * <p>The vulnerability status of the image. Valid values:</p>
         * <ul>
         * <li><strong>YES</strong>: Vulnerabilities exist.</li>
         * <li><strong>NO</strong>: No vulnerabilities exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>YES</p>
         */
        @NameInMap("VulStatus")
        public String vulStatus;

        public static DescribeImageListResponseBodyImageList build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageListResponseBodyImageList self = new DescribeImageListResponseBodyImageList();
            return TeaModel.build(map, self);
        }

        public DescribeImageListResponseBodyImageList setAlarmCount(Integer alarmCount) {
            this.alarmCount = alarmCount;
            return this;
        }
        public Integer getAlarmCount() {
            return this.alarmCount;
        }

        public DescribeImageListResponseBodyImageList setAlarmStatus(String alarmStatus) {
            this.alarmStatus = alarmStatus;
            return this;
        }
        public String getAlarmStatus() {
            return this.alarmStatus;
        }

        public DescribeImageListResponseBodyImageList setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public DescribeImageListResponseBodyImageList setEndpoints(String endpoints) {
            this.endpoints = endpoints;
            return this;
        }
        public String getEndpoints() {
            return this.endpoints;
        }

        public DescribeImageListResponseBodyImageList setImageCreate(Long imageCreate) {
            this.imageCreate = imageCreate;
            return this;
        }
        public Long getImageCreate() {
            return this.imageCreate;
        }

        public DescribeImageListResponseBodyImageList setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public DescribeImageListResponseBodyImageList setImageSize(Long imageSize) {
            this.imageSize = imageSize;
            return this;
        }
        public Long getImageSize() {
            return this.imageSize;
        }

        public DescribeImageListResponseBodyImageList setImageUpdate(Long imageUpdate) {
            this.imageUpdate = imageUpdate;
            return this;
        }
        public Long getImageUpdate() {
            return this.imageUpdate;
        }

        public DescribeImageListResponseBodyImageList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeImageListResponseBodyImageList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeImageListResponseBodyImageList setRepoName(String repoName) {
            this.repoName = repoName;
            return this;
        }
        public String getRepoName() {
            return this.repoName;
        }

        public DescribeImageListResponseBodyImageList setRepoNamespace(String repoNamespace) {
            this.repoNamespace = repoNamespace;
            return this;
        }
        public String getRepoNamespace() {
            return this.repoNamespace;
        }

        public DescribeImageListResponseBodyImageList setRepoType(String repoType) {
            this.repoType = repoType;
            return this;
        }
        public String getRepoType() {
            return this.repoType;
        }

        public DescribeImageListResponseBodyImageList setRiskStatus(String riskStatus) {
            this.riskStatus = riskStatus;
            return this;
        }
        public String getRiskStatus() {
            return this.riskStatus;
        }

        public DescribeImageListResponseBodyImageList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeImageListResponseBodyImageList setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public DescribeImageListResponseBodyImageList setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public DescribeImageListResponseBodyImageList setVulCount(Integer vulCount) {
            this.vulCount = vulCount;
            return this;
        }
        public Integer getVulCount() {
            return this.vulCount;
        }

        public DescribeImageListResponseBodyImageList setVulStatus(String vulStatus) {
            this.vulStatus = vulStatus;
            return this;
        }
        public String getVulStatus() {
            return this.vulStatus;
        }

    }

    public static class DescribeImageListResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of images returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of images that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeImageListResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageListResponseBodyPageInfo self = new DescribeImageListResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeImageListResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeImageListResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeImageListResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeImageListResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
