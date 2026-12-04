// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateSatelliteResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The newly created environment agent, which includes the binding token.</p>
     */
    @NameInMap("satellite")
    public CreateSatelliteResponseBodySatellite satellite;

    public static CreateSatelliteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSatelliteResponseBody self = new CreateSatelliteResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSatelliteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSatelliteResponseBody setSatellite(CreateSatelliteResponseBodySatellite satellite) {
        this.satellite = satellite;
        return this;
    }
    public CreateSatelliteResponseBodySatellite getSatellite() {
        return this.satellite;
    }

    public static class CreateSatelliteResponseBodySatellite extends TeaModel {
        /**
         * <p>The creation time in ISO 8601 format (UTC), accurate to the second.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The description of the environment agent. If not set, this value is an empty string.</p>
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
         * <p>The binding token, in the format of st- followed by 32 lowercase hexadecimal characters. It is used to bind a machine to the environment agent. Keep this token secure because anyone with the token can bind a machine to this environment agent. After a machine is unbound, you can use the same token to bind a different machine.</p>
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
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static CreateSatelliteResponseBodySatellite build(java.util.Map<String, ?> map) throws Exception {
            CreateSatelliteResponseBodySatellite self = new CreateSatelliteResponseBodySatellite();
            return TeaModel.build(map, self);
        }

        public CreateSatelliteResponseBodySatellite setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public CreateSatelliteResponseBodySatellite setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateSatelliteResponseBodySatellite setSatelliteId(String satelliteId) {
            this.satelliteId = satelliteId;
            return this;
        }
        public String getSatelliteId() {
            return this.satelliteId;
        }

        public CreateSatelliteResponseBodySatellite setSatelliteName(String satelliteName) {
            this.satelliteName = satelliteName;
            return this;
        }
        public String getSatelliteName() {
            return this.satelliteName;
        }

        public CreateSatelliteResponseBodySatellite setToken(String token) {
            this.token = token;
            return this;
        }
        public String getToken() {
            return this.token;
        }

        public CreateSatelliteResponseBodySatellite setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
