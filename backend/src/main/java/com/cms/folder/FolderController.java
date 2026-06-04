package com.cms.folder;

import com.cms.common.Result;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/folders")
public class FolderController {

    private final FolderServiceImpl folderService;

    public FolderController(FolderServiceImpl folderService) {
        this.folderService = folderService;
    }

    @GetMapping("/root")
    public Result<List<Folder>> getRootFolders(@RequestParam(defaultValue = "false") boolean portalMode) {
        return Result.ok(folderService.getRootFolders());
    }

    @GetMapping("/{folderCode}/children")
    public Result<Map<String, Object>> getChildren(@PathVariable String folderCode,
                                                   @RequestParam(defaultValue = "false") boolean portalMode) {
        return Result.ok(folderService.getChildren(folderCode, portalMode));
    }

    @PostMapping
    public Result<Folder> create(@Valid @RequestBody FolderCreateRequest request) {
        Folder folder = new Folder();
        folder.setParentFolderCode(request.parentFolderCode());
        folder.setTitle(request.title());
        folder.setDescription(request.description());
        folder.setActive(request.active());
        return Result.ok(folderService.create(folder));
    }

    @PutMapping("/{folderCode}")
    public Result<Folder> update(@PathVariable String folderCode, @Valid @RequestBody FolderUpdateRequest request) {
        Folder folder = new Folder();
        folder.setTitle(request.title());
        folder.setDescription(request.description());
        folder.setActive(request.active());
        return Result.ok(folderService.update(folderCode, folder));
    }

    @DeleteMapping("/{folderCode}")
    public Result<String> delete(@PathVariable String folderCode) {
        folderService.delete(folderCode);
        return Result.ok("Folder deleted");
    }
}

record FolderCreateRequest(
    String parentFolderCode,
    @NotBlank(message = "title is required") String title,
    String description,
    Boolean active
) {
}

record FolderUpdateRequest(
    @NotBlank(message = "title is required") String title,
    String description,
    Boolean active
) {
}
