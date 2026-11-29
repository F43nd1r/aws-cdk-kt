package com.faendir.awscdkkt.generated.services.notifications

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.notifications.CfnManagedNotificationAdditionalChannelAssociation
import software.amazon.awscdk.services.notifications.CfnManagedNotificationAdditionalChannelAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnManagedNotificationAdditionalChannelAssociation(
  id: String,
  props: CfnManagedNotificationAdditionalChannelAssociationProps,
  initializer: @AwsCdkDsl CfnManagedNotificationAdditionalChannelAssociation.() -> Unit = {},
): CfnManagedNotificationAdditionalChannelAssociation = CfnManagedNotificationAdditionalChannelAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnManagedNotificationAdditionalChannelAssociation(id: String, initializer: @AwsCdkDsl CfnManagedNotificationAdditionalChannelAssociation.Builder.() -> Unit = {}): CfnManagedNotificationAdditionalChannelAssociation = CfnManagedNotificationAdditionalChannelAssociation.Builder.create(this, id).apply(initializer).build()
