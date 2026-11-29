package com.faendir.awscdkkt.generated.services.redshift

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.redshift.CfnSnapshotCopyGrant
import software.amazon.awscdk.services.redshift.CfnSnapshotCopyGrantProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSnapshotCopyGrant(
  id: String,
  props: CfnSnapshotCopyGrantProps,
  initializer: @AwsCdkDsl CfnSnapshotCopyGrant.() -> Unit = {},
): CfnSnapshotCopyGrant = CfnSnapshotCopyGrant(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSnapshotCopyGrant(id: String, initializer: @AwsCdkDsl CfnSnapshotCopyGrant.Builder.() -> Unit = {}): CfnSnapshotCopyGrant = CfnSnapshotCopyGrant.Builder.create(this, id).apply(initializer).build()
