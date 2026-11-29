package com.faendir.awscdkkt.generated.services.identitystore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.identitystore.CfnGroupMembership
import software.amazon.awscdk.services.identitystore.CfnGroupMembershipProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGroupMembership(
  id: String,
  props: CfnGroupMembershipProps,
  initializer: @AwsCdkDsl CfnGroupMembership.() -> Unit = {},
): CfnGroupMembership = CfnGroupMembership(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGroupMembership(id: String, initializer: @AwsCdkDsl CfnGroupMembership.Builder.() -> Unit = {}): CfnGroupMembership = CfnGroupMembership.Builder.create(this, id).apply(initializer).build()
