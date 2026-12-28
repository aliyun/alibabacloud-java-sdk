// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeNotificationTargetsResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>81A7C20D-CED4-2B35-A518-6D7E92407483</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of notification targets returned in this query. Each target includes an identifier, a display name, and a list of channels.</p>
     */
    @NameInMap("targets")
    public java.util.List<DescribeNotificationTargetsResponseBodyTargets> targets;

    /**
     * <p>The number of notification targets returned in this request, which is equal to the number of elements in <code>targets</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static DescribeNotificationTargetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationTargetsResponseBody self = new DescribeNotificationTargetsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationTargetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNotificationTargetsResponseBody setTargets(java.util.List<DescribeNotificationTargetsResponseBodyTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<DescribeNotificationTargetsResponseBodyTargets> getTargets() {
        return this.targets;
    }

    public DescribeNotificationTargetsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeNotificationTargetsResponseBodyTargetsChannels extends TeaModel {
        /**
         * <p>The notification address of the channel. Email channels return email addresses, SMS and call channels return phone numbers, and webhook channels return webhook URLs.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
         */
        @NameInMap("address")
        public String address;

        /**
         * <p>The type of the channel. The valid values are the same as the enum values of the <code>channelType</code> request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>EMAIL</p>
         */
        @NameInMap("channelType")
        public String channelType;

        /**
         * <p>Indicates whether the channel address is verified. This field is returned only for email, SMS, and call channels. A value of <code>true</code> indicates that the address is verified. A value of <code>false</code> indicates that the address is not verified.</p>
         */
        @NameInMap("verified")
        public Boolean verified;

        public static DescribeNotificationTargetsResponseBodyTargetsChannels build(java.util.Map<String, ?> map) throws Exception {
            DescribeNotificationTargetsResponseBodyTargetsChannels self = new DescribeNotificationTargetsResponseBodyTargetsChannels();
            return TeaModel.build(map, self);
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setVerified(Boolean verified) {
            this.verified = verified;
            return this;
        }
        public Boolean getVerified() {
            return this.verified;
        }

    }

    public static class DescribeNotificationTargetsResponseBodyTargets extends TeaModel {
        /**
         * <p>The list of notification channels returned in this query. If <code>channelType</code> is specified, only channels of that type are returned for each target.</p>
         */
        @NameInMap("channels")
        public java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> channels;

        /**
         * <p>The identifier of the notification target. You can use this value to specify the receiving target when sending notifications.</p>
         * 
         * <strong>example:</strong>
         * <p>opscontact</p>
         */
        @NameInMap("identifier")
        public String identifier;

        /**
         * <p>The display name of the notification target.</p>
         * 
         * <strong>example:</strong>
         * <p>Operations Duty</p>
         */
        @NameInMap("name")
        public String name;

        public static DescribeNotificationTargetsResponseBodyTargets build(java.util.Map<String, ?> map) throws Exception {
            DescribeNotificationTargetsResponseBodyTargets self = new DescribeNotificationTargetsResponseBodyTargets();
            return TeaModel.build(map, self);
        }

        public DescribeNotificationTargetsResponseBodyTargets setChannels(java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> channels) {
            this.channels = channels;
            return this;
        }
        public java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> getChannels() {
            return this.channels;
        }

        public DescribeNotificationTargetsResponseBodyTargets setIdentifier(String identifier) {
            this.identifier = identifier;
            return this;
        }
        public String getIdentifier() {
            return this.identifier;
        }

        public DescribeNotificationTargetsResponseBodyTargets setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
