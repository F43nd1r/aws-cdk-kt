package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.events.Archive
import software.amazon.awscdk.services.events.ArchiveProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.archive(
  id: String,
  props: ArchiveProps,
  initializer: @AwsCdkDsl Archive.() -> Unit = {},
): Archive = Archive(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildArchive(id: String, initializer: @AwsCdkDsl Archive.Builder.() -> Unit = {}): Archive = Archive.Builder.create(this, id).apply(initializer).build()
