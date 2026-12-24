// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SyncNotifyTargetFromV1ManuallyResponseBody extends TeaModel {
    /**
     * <p>The synchronization results of notification recipients, including the merge results and conflict records for contacts, contact groups, custom webhooks, notification robots, and duty schedules.</p>
     */
    @NameInMap("data")
    public SyncNotifyTargetFromV1ManuallyResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A6F2C4D1-9A13-4D23-8B67-1A2B3C4D5E6F</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SyncNotifyTargetFromV1ManuallyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SyncNotifyTargetFromV1ManuallyResponseBody self = new SyncNotifyTargetFromV1ManuallyResponseBody();
        return TeaModel.build(map, self);
    }

    public SyncNotifyTargetFromV1ManuallyResponseBody setData(SyncNotifyTargetFromV1ManuallyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SyncNotifyTargetFromV1ManuallyResponseBodyData getData() {
        return this.data;
    }

    public SyncNotifyTargetFromV1ManuallyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SyncNotifyTargetFromV1ManuallyResponseBodyData extends TeaModel {
        /**
         * <p>The contact group conflicts detected during this synchronization. The key is the contact group identifier <code>identifier</code>, and the value is the list of conflict records for the identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;group1&quot;:[{&quot;identifier&quot;:&quot;group1&quot;,&quot;name&quot;:&quot;O&amp;M contact group&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;group1&quot;,&quot;name&quot;:&quot;group1&quot;,&quot;source&quot;:&quot;CMS&quot;}]}</p>
         */
        @NameInMap("conflictContactGroups")
        public java.util.Map<String, java.util.List<MergeContactGroup>> conflictContactGroups;

        /**
         * <p>The contact conflicts detected during this synchronization. The key is the contact identifier <code>identifier</code>, and the value is the list of conflict records for the identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;contact1&quot;:[{&quot;identifier&quot;:&quot;contact1&quot;,&quot;name&quot;:&quot;John ARMS&quot;,&quot;source&quot;:&quot;ARMS&quot;},{&quot;identifier&quot;:&quot;contact1&quot;,&quot;name&quot;:&quot;John SLS&quot;,&quot;source&quot;:&quot;SLS&quot;}]}</p>
         */
        @NameInMap("conflictContacts")
        public java.util.Map<String, java.util.List<MergeContact>> conflictContacts;

        /**
         * <p>The identifier conflicts of duty schedules. The key is the duty schedule identifier <code>identifier</code>, and the value is the list of source schedules that share the same identifier with existing schedules in CloudMonitor 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ops-oncall&quot;:[{&quot;identifier&quot;:&quot;ops-oncall&quot;,&quot;name&quot;:&quot;ops-oncall&quot;,&quot;source&quot;:&quot;CMS&quot;}]}</p>
         */
        @NameInMap("conflictDuties")
        public java.util.Map<String, java.util.List<MergeOncallSchedule>> conflictDuties;

        /**
         * <p>The notification robot conflicts detected during this synchronization. The key is the configuration identifier <code>identifier</code>, and the value is the list of conflict-related records for the identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;robot-demo-1&quot;:[{&quot;identifier&quot;:&quot;robot-demo-1&quot;,&quot;name&quot;:&quot;Cloud monitoring alert robot&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;robot-demo-1&quot;,&quot;name&quot;:&quot;ARMS alert robot&quot;,&quot;source&quot;:&quot;ARMS&quot;}]}</p>
         */
        @NameInMap("conflictRobots")
        public java.util.Map<String, java.util.List<MergeRobot>> conflictRobots;

        /**
         * <p>The custom webhook conflicts detected during this synchronization. The key is the configuration identifier <code>identifier</code>, and the value is the list of conflict-related records for the identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;webhook1&quot;:[{&quot;identifier&quot;:&quot;webhook1&quot;,&quot;name&quot;:&quot;Cloud monitoring alert callback&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;webhook1&quot;,&quot;name&quot;:&quot;ARMS alert callback&quot;,&quot;source&quot;:&quot;ARMS&quot;}]}</p>
         */
        @NameInMap("conflictWebhooks")
        public java.util.Map<String, java.util.List<MergeWebhook>> conflictWebhooks;

        /**
         * <p>The list of contact groups merged into CloudMonitor 2.0 during this synchronization.</p>
         */
        @NameInMap("mergedContactGroups")
        public java.util.List<MergeContactGroup> mergedContactGroups;

        /**
         * <p>The list of contacts merged into CloudMonitor 2.0 during this synchronization.</p>
         */
        @NameInMap("mergedContacts")
        public java.util.List<MergeContact> mergedContacts;

        /**
         * <p>The list of duty schedules generated for CloudMonitor 2.0 during this synchronization.</p>
         */
        @NameInMap("mergedDuties")
        public java.util.List<MergeOncallSchedule> mergedDuties;

        /**
         * <p>The list of notification robots merged into CloudMonitor 2.0 during this synchronization.</p>
         */
        @NameInMap("mergedRobots")
        public java.util.List<MergeRobot> mergedRobots;

        /**
         * <p>The list of custom webhooks merged into CloudMonitor 2.0 during this synchronization.</p>
         */
        @NameInMap("mergedWebhooks")
        public java.util.List<MergeWebhook> mergedWebhooks;

        public static SyncNotifyTargetFromV1ManuallyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SyncNotifyTargetFromV1ManuallyResponseBodyData self = new SyncNotifyTargetFromV1ManuallyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setConflictContactGroups(java.util.Map<String, java.util.List<MergeContactGroup>> conflictContactGroups) {
            this.conflictContactGroups = conflictContactGroups;
            return this;
        }
        public java.util.Map<String, java.util.List<MergeContactGroup>> getConflictContactGroups() {
            return this.conflictContactGroups;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setConflictContacts(java.util.Map<String, java.util.List<MergeContact>> conflictContacts) {
            this.conflictContacts = conflictContacts;
            return this;
        }
        public java.util.Map<String, java.util.List<MergeContact>> getConflictContacts() {
            return this.conflictContacts;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setConflictDuties(java.util.Map<String, java.util.List<MergeOncallSchedule>> conflictDuties) {
            this.conflictDuties = conflictDuties;
            return this;
        }
        public java.util.Map<String, java.util.List<MergeOncallSchedule>> getConflictDuties() {
            return this.conflictDuties;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setConflictRobots(java.util.Map<String, java.util.List<MergeRobot>> conflictRobots) {
            this.conflictRobots = conflictRobots;
            return this;
        }
        public java.util.Map<String, java.util.List<MergeRobot>> getConflictRobots() {
            return this.conflictRobots;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setConflictWebhooks(java.util.Map<String, java.util.List<MergeWebhook>> conflictWebhooks) {
            this.conflictWebhooks = conflictWebhooks;
            return this;
        }
        public java.util.Map<String, java.util.List<MergeWebhook>> getConflictWebhooks() {
            return this.conflictWebhooks;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setMergedContactGroups(java.util.List<MergeContactGroup> mergedContactGroups) {
            this.mergedContactGroups = mergedContactGroups;
            return this;
        }
        public java.util.List<MergeContactGroup> getMergedContactGroups() {
            return this.mergedContactGroups;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setMergedContacts(java.util.List<MergeContact> mergedContacts) {
            this.mergedContacts = mergedContacts;
            return this;
        }
        public java.util.List<MergeContact> getMergedContacts() {
            return this.mergedContacts;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setMergedDuties(java.util.List<MergeOncallSchedule> mergedDuties) {
            this.mergedDuties = mergedDuties;
            return this;
        }
        public java.util.List<MergeOncallSchedule> getMergedDuties() {
            return this.mergedDuties;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setMergedRobots(java.util.List<MergeRobot> mergedRobots) {
            this.mergedRobots = mergedRobots;
            return this;
        }
        public java.util.List<MergeRobot> getMergedRobots() {
            return this.mergedRobots;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBodyData setMergedWebhooks(java.util.List<MergeWebhook> mergedWebhooks) {
            this.mergedWebhooks = mergedWebhooks;
            return this;
        }
        public java.util.List<MergeWebhook> getMergedWebhooks() {
            return this.mergedWebhooks;
        }

    }

}
