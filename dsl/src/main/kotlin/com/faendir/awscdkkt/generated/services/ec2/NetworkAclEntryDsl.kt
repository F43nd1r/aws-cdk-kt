package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.NetworkAclEntry
import software.amazon.awscdk.services.ec2.NetworkAclEntryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkAclEntry(
  id: String,
  props: NetworkAclEntryProps,
  initializer: @AwsCdkDsl NetworkAclEntry.() -> Unit = {},
): NetworkAclEntry = NetworkAclEntry(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildNetworkAclEntry(id: String, initializer: @AwsCdkDsl NetworkAclEntry.Builder.() -> Unit = {}): NetworkAclEntry = NetworkAclEntry.Builder.create(this, id).apply(initializer).build()
