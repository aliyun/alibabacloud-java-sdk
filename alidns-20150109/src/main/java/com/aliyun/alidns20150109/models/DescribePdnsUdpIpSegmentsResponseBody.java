// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsUdpIpSegmentsResponseBody extends TeaModel {
    /**
     * <p>The list of IP address segments.</p>
     */
    @NameInMap("IpSegments")
    public java.util.List<DescribePdnsUdpIpSegmentsResponseBodyIpSegments> ipSegments;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPages")
    public String totalPages;

    public static DescribePdnsUdpIpSegmentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsUdpIpSegmentsResponseBody self = new DescribePdnsUdpIpSegmentsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsUdpIpSegmentsResponseBody setIpSegments(java.util.List<DescribePdnsUdpIpSegmentsResponseBodyIpSegments> ipSegments) {
        this.ipSegments = ipSegments;
        return this;
    }
    public java.util.List<DescribePdnsUdpIpSegmentsResponseBodyIpSegments> getIpSegments() {
        return this.ipSegments;
    }

    public DescribePdnsUdpIpSegmentsResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsUdpIpSegmentsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsUdpIpSegmentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePdnsUdpIpSegmentsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public DescribePdnsUdpIpSegmentsResponseBody setTotalPages(String totalPages) {
        this.totalPages = totalPages;
        return this;
    }
    public String getTotalPages() {
        return this.totalPages;
    }

    public static class DescribePdnsUdpIpSegmentsResponseBodyIpSegments extends TeaModel {
        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-04-30 19:08:23</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The creation UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1718092411000</p>
         */
        @NameInMap("CreateTimestamp")
        public Long createTimestamp;

        /**
         * <p>The record ID.</p>
         * 
         * <strong>example:</strong>
         * <p>210910498000011</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>39.165.97.159</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The subnet mask.</p>
         * 
         * <strong>example:</strong>
         * <p>MD5</p>
         */
        @NameInMap("Mask")
        public Long mask;

        /**
         * <p>The name of the IP address segment.</p>
         * 
         * <strong>example:</strong>
         * <p>ali</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The SecretKey for the UDP access IP address segment configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>5cpxVpnSA-whK0lZzdfVJg</p>
         */
        @NameInMap("SecretKey")
        public String secretKey;

        /**
         * <p>The status of the IP address segment. Valid values:</p>
         * <ul>
         * <li><strong>active</strong>: active.</li>
         * <li><strong>inuse</strong>: in use.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>finacialLocked</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-05-30 20:08:23</p>
         */
        @NameInMap("UpdateDate")
        public String updateDate;

        public static DescribePdnsUdpIpSegmentsResponseBodyIpSegments build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsUdpIpSegmentsResponseBodyIpSegments self = new DescribePdnsUdpIpSegmentsResponseBodyIpSegments();
            return TeaModel.build(map, self);
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setMask(Long mask) {
            this.mask = mask;
            return this;
        }
        public Long getMask() {
            return this.mask;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setSecretKey(String secretKey) {
            this.secretKey = secretKey;
            return this;
        }
        public String getSecretKey() {
            return this.secretKey;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public DescribePdnsUdpIpSegmentsResponseBodyIpSegments setUpdateDate(String updateDate) {
            this.updateDate = updateDate;
            return this;
        }
        public String getUpdateDate() {
            return this.updateDate;
        }

    }

}
