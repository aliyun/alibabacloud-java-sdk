// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class Gym extends TeaModel {
    /**
     * <p>The list of recent gym action records in descending order of update time. This corresponds to InvokeGymAction. ListGyms omits the params and result fields of each action.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;action&quot;:&quot;smoke&quot;,&quot;status&quot;:&quot;passed&quot;,&quot;triggerId&quot;:&quot;smoke-001&quot;}]</p>
     */
    @NameInMap("actions")
    public java.util.List<GymAction> actions;

    /**
     * <p>The gym assets. This field is returned only when includeAssets is set to true in GetGym. The prompt and skill bodies share a 1.5 MiB budget.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;prompts&quot;:[{&quot;assetId&quot;:&quot;prompt-system&quot;,&quot;name&quot;:&quot;system.md&quot;,&quot;targetId&quot;:&quot;prompts/system.md&quot;,&quot;content&quot;:&quot;请回答用户的问题。&quot;}],&quot;skills&quot;:[],&quot;truncated&quot;:false}</p>
     */
    @NameInMap("assets")
    public GymAssets assets;

    /**
     * <p>The type-specific extended configuration, merged by explicit subfields.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The time when the resource was created in ISO 8601 format. The original value is retained upon the first binding.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T08:45:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The description of the gym, which can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Linux gym for the Q&amp;A bot</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The desired O&amp;M state. Valid values: active, draining, and disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("desiredState")
    public String desiredState;

    /**
     * <p>The display name of the gym, which must be 1 to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Q&amp;A bot gym</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The gym ID, which is an immutable canonical lowercase UUIDv4 after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440001</p>
     */
    @NameInMap("gymId")
    public String gymId;

    /**
     * <p>The health diagnostic code. This value is an empty string when the gym is healthy and ready.</p>
     * 
     * <strong>example:</strong>
     * <p>missing_python</p>
     */
    @NameInMap("healthCode")
    public String healthCode;

    /**
     * <p>The time of the last heartbeat in ISO 8601 format. This field is omitted if the gym has not been registered for the first time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T08:45:00Z</p>
     */
    @NameInMap("lastSeenAt")
    public String lastSeenAt;

    /**
     * <p>The maximum number of parallel items per run reported by the client gym.yaml file. This parameter is read-only. The value is 0 if the gym is not registered.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("maxConcurrency")
    public Long maxConcurrency;

    /**
     * <p>The occupancy status. Valid values: idle, busy, and needs_restore.</p>
     * 
     * <strong>example:</strong>
     * <p>idle</p>
     */
    @NameInMap("occupancy")
    public String occupancy;

    /**
     * <p>The identifier of the entity that currently occupies the gym, such as a run ID. This value is an empty string when the gym is idle.</p>
     * 
     * <strong>example:</strong>
     * <p>run_9c314b73e1af55a0</p>
     */
    @NameInMap("occupiedBy")
    public String occupiedBy;

    /**
     * <p>The read-only runtime and observation information interpreted by the gym type, such as the client version, resource metrics, and in-flight execution progress reported by local_gym. Unreported fields are omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;clientVersion&quot;:&quot;0.4.0&quot;,&quot;protocolVersion&quot;:&quot;v1&quot;,&quot;keyEnrolled&quot;:true}</p>
     */
    @NameInMap("runtimeInfo")
    public java.util.Map<String, ?> runtimeInfo;

    /**
     * <p>The running status. Valid values: pending, online, degraded, and offline. If the gym is online but fails self-checks, the status converges to degraded.</p>
     * 
     * <strong>example:</strong>
     * <p>online</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The type of the gym. This parameter is immutable after creation. The current valid value is local_gym.</p>
     * 
     * <strong>example:</strong>
     * <p>local_gym</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The time when the resource was last updated in ISO 8601 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T08:45:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static Gym build(java.util.Map<String, ?> map) throws Exception {
        Gym self = new Gym();
        return TeaModel.build(map, self);
    }

    public Gym setActions(java.util.List<GymAction> actions) {
        this.actions = actions;
        return this;
    }
    public java.util.List<GymAction> getActions() {
        return this.actions;
    }

    public Gym setAssets(GymAssets assets) {
        this.assets = assets;
        return this;
    }
    public GymAssets getAssets() {
        return this.assets;
    }

    public Gym setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public Gym setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public Gym setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public Gym setDesiredState(String desiredState) {
        this.desiredState = desiredState;
        return this;
    }
    public String getDesiredState() {
        return this.desiredState;
    }

    public Gym setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public Gym setGymId(String gymId) {
        this.gymId = gymId;
        return this;
    }
    public String getGymId() {
        return this.gymId;
    }

    public Gym setHealthCode(String healthCode) {
        this.healthCode = healthCode;
        return this;
    }
    public String getHealthCode() {
        return this.healthCode;
    }

    public Gym setLastSeenAt(String lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
        return this;
    }
    public String getLastSeenAt() {
        return this.lastSeenAt;
    }

    public Gym setMaxConcurrency(Long maxConcurrency) {
        this.maxConcurrency = maxConcurrency;
        return this;
    }
    public Long getMaxConcurrency() {
        return this.maxConcurrency;
    }

    public Gym setOccupancy(String occupancy) {
        this.occupancy = occupancy;
        return this;
    }
    public String getOccupancy() {
        return this.occupancy;
    }

    public Gym setOccupiedBy(String occupiedBy) {
        this.occupiedBy = occupiedBy;
        return this;
    }
    public String getOccupiedBy() {
        return this.occupiedBy;
    }

    public Gym setRuntimeInfo(java.util.Map<String, ?> runtimeInfo) {
        this.runtimeInfo = runtimeInfo;
        return this;
    }
    public java.util.Map<String, ?> getRuntimeInfo() {
        return this.runtimeInfo;
    }

    public Gym setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public Gym setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public Gym setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static class GymAssets extends TeaModel {
        /**
         * <p>The prompt snapshot entries.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;assetId&quot;:&quot;prompt-system&quot;,&quot;name&quot;:&quot;system.md&quot;,&quot;targetId&quot;:&quot;prompts/system.md&quot;,&quot;content&quot;:&quot;请回答用户的问题。&quot;}]</p>
         */
        @NameInMap("prompts")
        public java.util.List<GymAsset> prompts;

        /**
         * <p>The skill snapshot entries.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;support&quot;,&quot;targetId&quot;:&quot;skills/support/SKILL.md&quot;,&quot;version&quot;:&quot;1.0.0&quot;}]</p>
         */
        @NameInMap("skills")
        public java.util.List<GymAsset> skills;

        /**
         * <p>Specifies whether the snapshot or returned asset content is truncated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("truncated")
        public Boolean truncated;

        public static GymAssets build(java.util.Map<String, ?> map) throws Exception {
            GymAssets self = new GymAssets();
            return TeaModel.build(map, self);
        }

        public GymAssets setPrompts(java.util.List<GymAsset> prompts) {
            this.prompts = prompts;
            return this;
        }
        public java.util.List<GymAsset> getPrompts() {
            return this.prompts;
        }

        public GymAssets setSkills(java.util.List<GymAsset> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<GymAsset> getSkills() {
            return this.skills;
        }

        public GymAssets setTruncated(Boolean truncated) {
            this.truncated = truncated;
            return this;
        }
        public Boolean getTruncated() {
            return this.truncated;
        }

    }

}
