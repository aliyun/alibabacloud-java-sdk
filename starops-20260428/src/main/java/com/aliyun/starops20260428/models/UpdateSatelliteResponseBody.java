// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The updated environment agent, including the binding token.</p>
     */
    @NameInMap("satellite")
    public UpdateSatelliteResponseBodySatellite satellite;

    public static UpdateSatelliteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteResponseBody self = new UpdateSatelliteResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateSatelliteResponseBody setSatellite(UpdateSatelliteResponseBodySatellite satellite) {
        this.satellite = satellite;
        return this;
    }
    public UpdateSatelliteResponseBodySatellite getSatellite() {
        return this.satellite;
    }

    public static class UpdateSatelliteResponseBodySatellite extends TeaModel {
        /**
         * <p>The creation time in ISO 8601 format (UTC), accurate to the second.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The description of the environment agent. If not set, this field is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Environment agent in the production network</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The ID of the environment agent (Satellite).</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        @NameInMap("satelliteId")
        public String satelliteId;

        /**
         * <p>The name of the environment agent.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-network</p>
         */
        @NameInMap("satelliteName")
        public String satelliteName;

        /**
         * <p>The binding token. The format is st- followed by 32 lowercase hexadecimal characters. This token is used to bind the environment agent to a machine. Possession of this token allows you to bind a machine to this environment agent. Keep it secure. After a machine is unbound, you can use the same token to rebind another machine.</p>
         * 
         * <strong>example:</strong>
         * <p>st-0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("token")
        public String token;

        /**
         * <p>The last update time in ISO 8601 format (UTC), accurate to the second.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-14T09:30:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static UpdateSatelliteResponseBodySatellite build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteResponseBodySatellite self = new UpdateSatelliteResponseBodySatellite();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteResponseBodySatellite setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public UpdateSatelliteResponseBodySatellite setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateSatelliteResponseBodySatellite setSatelliteId(String satelliteId) {
            this.satelliteId = satelliteId;
            return this;
        }
        public String getSatelliteId() {
            return this.satelliteId;
        }

        public UpdateSatelliteResponseBodySatellite setSatelliteName(String satelliteName) {
            this.satelliteName = satelliteName;
            return this;
        }
        public String getSatelliteName() {
            return this.satelliteName;
        }

        public UpdateSatelliteResponseBodySatellite setToken(String token) {
            this.token = token;
            return this;
        }
        public String getToken() {
            return this.token;
        }

        public UpdateSatelliteResponseBodySatellite setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
